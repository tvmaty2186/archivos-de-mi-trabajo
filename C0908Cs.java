package com.facebook.ads.redexgen.X;

import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0908Cs extends AnimationAnimationListenerC2494qb {
    public final /* synthetic */ C0907Cr A00;

    public C0908Cs(C0907Cr c0907Cr) {
        this.A00 = c0907Cr;
    }

    @Override // com.facebook.ads.redexgen.X.AnimationAnimationListenerC2494qb, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AbstractC2495qc.A0I(this.A00.A01);
        this.A00.A00.AFO();
    }
}
