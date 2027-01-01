package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C7F extends IB {
    public InterfaceC1865gD A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A08(NativeAdLayout nativeAdLayout, C1027Hi c1027Hi, NativeAd nativeAd, C2323nk c2323nk) {
        C2730uP c2730uP = new C2730uP(c1027Hi);
        MediaView mediaView = new MediaView(c1027Hi);
        AdOptionsView adOptionsView = new AdOptionsView(c1027Hi, nativeAd, nativeAdLayout);
        c2323nk.A09(adOptionsView, 28);
        this.A00 = new C0875Bl(c1027Hi, nativeAd, c2323nk, GT.A0L(nativeAd.getInternalNativeAd()).A1C(), c2730uP, mediaView, adOptionsView);
        AbstractC2495qc.A0O(nativeAdLayout, c2323nk.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, c2730uP, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.C2075jg, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
