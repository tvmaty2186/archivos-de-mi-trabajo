package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2519r0 extends LinearLayout {
    public static byte[] A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public final ImageView A00;
    public final ImageView A01;
    public final C1888ga A02;
    public final C1027Hi A03;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{118, 83};
    }

    static {
        A03();
        A08 = (int) (AbstractC2454px.A02 * 50.0f);
        A05 = (int) (AbstractC2454px.A02 * 10.0f);
        A06 = (int) (AbstractC2454px.A02 * 20.0f);
        A09 = (int) (AbstractC2454px.A02 * 4.0f);
        A07 = (int) (AbstractC2454px.A02 * 12.0f);
    }

    public C2519r0(C1027Hi c1027Hi, int i2) {
        super(c1027Hi);
        this.A03 = c1027Hi;
        this.A02 = AbstractC1889gb.A00(c1027Hi.A02());
        setOrientation(0);
        this.A00 = new ImageView(c1027Hi);
        this.A01 = new ImageView(c1027Hi);
        A04(i2);
    }

    private void A04(int i2) {
        EnumC2506qn enumC2506qn;
        A05(this.A00, EnumC2506qn.AD_CHOICES_ICON);
        if (i2 == 2) {
            setPadding(A05, A05 / 3, A05, A05 / 3);
            TextView textView = new TextView(this.A03);
            textView.setText(A02(0, 2, 108));
            textView.setTextColor(-1);
            textView.setPadding(0, A05 / 2, A05 / 2, A05 / 2);
            AbstractC2495qc.A0b(textView, true, 13);
            LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(-2, -2);
            textViewParams.gravity = 16;
            addView(textView, textViewParams);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A07, A07);
            layoutParams.gravity = 16;
            addView(this.A00, layoutParams);
            return;
        }
        setPadding(A05, A05, A05, A05);
        if (i2 == 1) {
            enumC2506qn = EnumC2506qn.AN_INFO_ICON;
        } else {
            enumC2506qn = EnumC2506qn.DEFAULT_INFO_ICON;
        }
        A05(this.A01, enumC2506qn);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(A06, A06);
        layoutParams2.gravity = 17;
        addView(this.A01, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(A06, A06);
        layoutParams3.setMargins(A09, 0, 0, 0);
        layoutParams3.gravity = 17;
        addView(this.A00, layoutParams3);
    }

    public static void A05(ImageView imageView, EnumC2506qn enumC2506qn) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(AbstractC2507qo.A01(enumC2506qn));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(C1825fZ c1825fZ, String str, C2301nO c2301nO, InterfaceC2528r9 interfaceC2528r9) {
        setOnClickListener(new ViewOnClickListenerC2518qz(this, c2301nO, interfaceC2528r9, str, c1825fZ));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(A08);
        gradientDrawable.setColor(i2);
        AbstractC2495qc.A0W(this, gradientDrawable);
    }

    public void setIconColors(int i2) {
        this.A00.setColorFilter(i2);
        this.A01.setColorFilter(i2);
    }
}
