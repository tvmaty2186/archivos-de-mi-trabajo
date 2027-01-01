package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ex, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0965Ex extends AbstractRunnableC2388oq {
    public final WeakReference<C1608c2> A00;

    public C0965Ex(C1608c2 c1608c2) {
        this.A00 = new WeakReference<>(c1608c2);
    }

    public C0965Ex(WeakReference<C1608c2> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        C1608c2 viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
