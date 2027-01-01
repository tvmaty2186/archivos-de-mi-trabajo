package com.facebook.ads.redexgen.X;

import android.R;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0977Fj extends AbstractRunnableC2388oq {
    public final /* synthetic */ AnimationAnimationListenerC2542rN A00;

    public C0977Fj(AnimationAnimationListenerC2542rN animationAnimationListenerC2542rN) {
        this.A00 = animationAnimationListenerC2542rN;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        this.A00.A00.finish(3);
        this.A00.A00.A05().overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}
