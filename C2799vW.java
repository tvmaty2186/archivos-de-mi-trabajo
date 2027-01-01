package com.facebook.ads.redexgen.X;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.vW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2799vW extends FrameLayout {
    public final int A00;
    public final RelativeLayout A01;
    public final ViewOnClickListenerC0953El A02;
    public static final int A05 = (int) (AbstractC2454px.A02 * 36.0f);
    public static final int A06 = (int) (AbstractC2454px.A02 * 36.0f);
    public static final int A03 = (int) (AbstractC2454px.A02 * 23.0f);
    public static final int A04 = (int) (AbstractC2454px.A02 * 3.0f);
    public static final int A07 = (int) (AbstractC2454px.A02 * 4.0f);

    public C2799vW(C1027Hi c1027Hi, ViewOnClickListenerC0953El viewOnClickListenerC0953El, LA la, InterfaceC2293nG interfaceC2293nG, InterfaceC2528r9 interfaceC2528r9, C1608c2 c1608c2, C2486qT c2486qT, C1813fN c1813fN, InterfaceC2712u7 interfaceC2712u7) {
        super(c1027Hi);
        this.A00 = c1813fN.A09(true);
        this.A01 = new RelativeLayout(c1027Hi);
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        this.A01.setClickable(false);
        A01(c1027Hi, la.A32().A0K().A05());
        if (viewOnClickListenerC0953El == null) {
            this.A02 = new ViewOnClickListenerC0953El(c1027Hi, la.A1X(), (C1813fN) null, interfaceC2293nG, interfaceC2528r9, c1608c2, c2486qT, la.A33());
        } else {
            this.A02 = viewOnClickListenerC0953El;
        }
        A03();
        this.A02.setCta(la.A32().A0K(), la.A37(), new HashMap(), interfaceC2712u7);
        this.A02.setIsInAppBrowser(true);
        FrameLayout.LayoutParams ctaButtonParams = new FrameLayout.LayoutParams(-1, -1);
        addView(this.A02, ctaButtonParams);
    }

    private void A00(C1027Hi c1027Hi, View view) {
        ImageView imageView = new ImageView(c1027Hi);
        imageView.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.MINIMIZE_ARROW));
        imageView.setRotation(180.0f);
        imageView.setClickable(false);
        imageView.setColorFilter(this.A00);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A03, A03);
        imageView.setPadding(A04, A04, A04, A04);
        layoutParams.addRule(2, view.getId());
        layoutParams.addRule(14);
        this.A01.addView(imageView, layoutParams);
    }

    private void A01(C1027Hi c1027Hi, String str) {
        Button button = new Button(c1027Hi);
        AbstractC2495qc.A0L(button);
        button.setPadding(A06, 0, A06, 0);
        button.setText(str.toUpperCase(Locale.getDefault()));
        button.setTextSize(14.0f);
        button.setTypeface(Typeface.defaultFromStyle(1));
        AbstractC2495qc.A0R(button, this.A00, A07);
        button.setTextColor(-16777216);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A05);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(button, ctaParams);
        A00(c1027Hi, button);
    }

    public final EnumC1767ec A02(String str) {
        return this.A02.A0E(str);
    }

    public final void A03() {
        this.A02.setBackgroundColor(0);
        this.A02.setTextColor(0);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(LA la, AbstractC2521r2 abstractC2521r2) {
        this.A02.A0I(la, abstractC2521r2);
    }

    public void setCta(C1815fP c1815fP, String str, HashMap<String, String> extras, InterfaceC2712u7 interfaceC2712u7) {
        this.A02.setCta(c1815fP, str, extras, interfaceC2712u7);
    }
}
