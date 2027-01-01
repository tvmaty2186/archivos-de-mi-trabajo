package com.facebook.ads.redexgen.X;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0907Cr extends AbstractRunnableC2388oq {
    public final /* synthetic */ InterfaceC2569ro A00;
    public final /* synthetic */ C2568rn A01;

    public C0907Cr(C2568rn c2568rn, InterfaceC2569ro interfaceC2569ro) {
        this.A01 = c2568rn;
        this.A00 = interfaceC2569ro;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new C0908Cs(this));
        this.A01.startAnimation(alphaAnimation);
    }
}
