package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeBannerAd;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0876Bm extends LinearLayout implements InterfaceC1865gD {
    public final NativeBannerAd A00;
    public final C1027Hi A01;
    public final ArrayList<View> A02;
    public static final int A04 = (int) (AbstractC2454px.A02 * 42.0f);
    public static final int A03 = (int) (AbstractC2454px.A02 * 48.0f);
    public static final int A05 = (int) (AbstractC2454px.A02 * 54.0f);
    public static final int A07 = (int) (AbstractC2454px.A02 * 4.0f);
    public static final int A06 = (int) (AbstractC2454px.A02 * 8.0f);

    public C0876Bm(C1027Hi c1027Hi, NativeBannerAd nativeBannerAd, C2323nk c2323nk, EnumC2324nl enumC2324nl, MediaView mediaView, AdOptionsView adOptionsView, C2621se c2621se) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams commonLayoutParams;
        super(c1027Hi);
        this.A02 = new ArrayList<>();
        this.A00 = nativeBannerAd;
        this.A01 = c1027Hi;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int iA00 = A00(enumC2324nl);
        C2731uQ c2731uQ = new C2731uQ(this.A01);
        c2731uQ.setFullCircleCorners(true);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iA00, iA00);
        c2731uQ.addView(mediaView, new LinearLayout.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        relativeLayout.addView(c2731uQ, layoutParams2);
        if (c2621se != null) {
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(10);
            layoutParams4.setMargins(AbstractC2452pv.A0B, AbstractC2452pv.A0B, AbstractC2452pv.A00, AbstractC2452pv.A00);
            relativeLayout.addView(c2621se, layoutParams4);
        }
        linearLayout.addView(relativeLayout, layoutParams3);
        View c1877gP = new C1877gP(c1027Hi, this.A00, enumC2324nl, c2323nk, adOptionsView);
        c1877gP.setPadding(A06, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.gravity = 16;
        linearLayout.addView(c1877gP, layoutParams5);
        if (enumC2324nl == EnumC2324nl.A0A) {
            setPadding(A07, A07, A07, A07);
            setOrientation(0);
            layoutParams = new LinearLayout.LayoutParams(0, -1);
            commonLayoutParams = new LinearLayout.LayoutParams(-2, -1);
            linearLayout.setPadding(0, 0, A07, 0);
        } else {
            setPadding(A06, A06, A06, A06);
            setOrientation(1);
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
            commonLayoutParams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setPadding(0, 0, 0, A06);
        }
        layoutParams.weight = 1.0f;
        addView(linearLayout, layoutParams);
        TextView textView = new TextView(getContext());
        textView.setPadding(A06, A07, A06, A07);
        c2323nk.A05(textView);
        textView.setText(this.A00.getAdCallToAction());
        addView(textView, commonLayoutParams);
        this.A02.add(mediaView);
        this.A02.add(textView);
    }

    public static int A00(EnumC2324nl enumC2324nl) {
        switch (enumC2324nl) {
            case A0A:
                return A04;
            case A06:
                return A03;
            default:
                return A05;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1865gD
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1865gD
    public ArrayList<View> getViewsForInteraction() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1865gD
    public final void unregisterView() {
        this.A00.unregisterView();
    }
}
