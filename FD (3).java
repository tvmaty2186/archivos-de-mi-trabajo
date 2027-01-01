package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class FD extends AbstractC2593sC {
    public static byte[] A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public final HorizontalScrollView A00;
    public final ImageView A01;
    public final LinearLayout A02;
    public final LinearLayout A03;
    public final C1888ga A04;
    public final C1027Hi A05;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{-57, -26, -24, -16, -92, -51, -48, -44, -58, -127, -94, -59, -127, -77, -58, -47, -48, -45, -43, -54, -49, -56};
    }

    static {
        A01();
        A09 = (int) (AbstractC2454px.A02 * 4.0f);
        A08 = (int) (AbstractC2454px.A02 * 10.0f);
        A07 = (int) (AbstractC2454px.A02 * 44.0f);
    }

    public FD(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, String str) {
        super(c1027Hi, interfaceC2293nG, str);
        this.A05 = c1027Hi;
        this.A04 = AbstractC1889gb.A00(c1027Hi.A02());
        this.A01 = new ImageView(getContext());
        this.A01.setPadding(A08, A08, A08, A08);
        this.A01.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.A01.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A07, A07);
        layoutParams.gravity = 16;
        this.A02 = new LinearLayout(getContext());
        this.A02.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 17;
        this.A00 = new HorizontalScrollView(getContext());
        this.A00.setHorizontalScrollBarEnabled(false);
        this.A00.setLayoutParams(layoutParams2);
        this.A00.addView(this.A02, layoutParams2);
        this.A03 = new LinearLayout(getContext());
        this.A03.setOrientation(0);
        AbstractC2495qc.A0O(this.A03, -218103809);
        this.A03.setMotionEventSplittingEnabled(false);
        this.A03.addView(this.A01, layoutParams);
        this.A03.addView(this.A00, layoutParams2);
        addView(this.A03, new FrameLayout.LayoutParams(-1, -1));
        this.A03.setClickable(true);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0O() {
        this.A01.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.CROSS));
        this.A01.setOnClickListener(new ViewOnClickListenerC2602sL(this));
        this.A01.setContentDescription(A00(4, 18, 89));
        C2597sG c2597sG = new C2597sG(this.A05);
        c2597sG.setData(this.A04.A0H(), EnumC2506qn.HIDE_AD);
        c2597sG.setOnClickListener(new ViewOnClickListenerC2603sM(this, c2597sG));
        C2597sG c2597sG2 = new C2597sG(this.A05);
        c2597sG2.setData(this.A04.A0L(), EnumC2506qn.REPORT_AD);
        c2597sG2.setOnClickListener(new ViewOnClickListenerC2604sN(this, c2597sG2));
        C2597sG c2597sG3 = new C2597sG(this.A05);
        c2597sG3.setData(this.A04.A0M(), EnumC2506qn.AD_CHOICES_ICON);
        c2597sG3.setOnClickListener(new ViewOnClickListenerC2605sO(this, c2597sG3));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A09, A09, A09);
        AbstractC2495qc.A0X(this.A03);
        this.A02.removeAllViews();
        this.A02.addView(c2597sG, layoutParams);
        this.A02.addView(c2597sG2, layoutParams);
        this.A02.addView(c2597sG3, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0P() {
        AbstractC2495qc.A0J(this);
        AbstractC2495qc.A0K(this);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0Q(C1892ge c1892ge, EnumC1890gc enumC1890gc) {
        this.A01.setOnClickListener(null);
        TextView textView = new TextView(getContext());
        AbstractC2495qc.A0b(textView, true, 14);
        textView.setText(this.A04.A0D());
        textView.setGravity(17);
        AbstractC2495qc.A0X(this.A03);
        this.A03.removeAllViews();
        this.A03.addView(textView, new LinearLayout.LayoutParams(-1, -1));
        super.A0Q(c1892ge, enumC1890gc);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0R(C1892ge c1892ge, EnumC1890gc enumC1890gc) {
        AbstractC2495qc.A0X(this.A03);
        this.A01.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.BACK_ARROW));
        this.A01.setOnClickListener(new ViewOnClickListenerC2606sP(this));
        this.A01.setContentDescription(A00(0, 4, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        this.A02.removeAllViews();
        this.A00.fullScroll(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A09, A09, A09);
        for (C1892ge c1892ge2 : c1892ge.A05()) {
            C2597sG c2597sG = new C2597sG(this.A05);
            c2597sG.setData(c1892ge2.A04(), null);
            c2597sG.setOnClickListener(new ViewOnClickListenerC2607sQ(this, c2597sG, c1892ge2));
            this.A02.addView(c2597sG, layoutParams);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final boolean A0S() {
        return true;
    }
}
