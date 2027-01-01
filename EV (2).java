package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class EV extends AbstractRunnableC2388oq {
    public final /* synthetic */ ET A00;

    public EV(ET et) {
        this.A00 = et;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        if (!this.A00.A0Z) {
            AbstractC2495qc.A0G(1000, this.A00.A0K);
        }
        this.A00.postDelayed(this, 2000L);
    }
}
