package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class AnimationAnimationListenerC2542rN implements Animation.AnimationListener {
    public final /* synthetic */ C2067jY A00;
    public final /* synthetic */ AbstractC0974Fg A01;
    public final /* synthetic */ AbstractC0974Fg A02;

    public AnimationAnimationListenerC2542rN(AbstractC0974Fg abstractC0974Fg, AbstractC0974Fg abstractC0974Fg2, C2067jY c2067jY) {
        this.A01 = abstractC0974Fg;
        this.A02 = abstractC0974Fg2;
        this.A00 = c2067jY;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A01.A06 = false;
        AbstractC2495qc.A0I(this.A02);
        new Handler().postDelayed(new C0977Fj(this), 200L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
