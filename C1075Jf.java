package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1075Jf extends AbstractRunnableC2388oq {
    public final /* synthetic */ HandlerC1870gI A00;

    public C1075Jf(HandlerC1870gI handlerC1870gI) {
        this.A00 = handlerC1870gI;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        this.A00.A09.AJZ(this.A00.A00);
        if (AbstractC2275my.A0I(this.A00.A0A)) {
            this.A00.A0J();
        }
        boolean retryScheduled = this.A00.A0I(AbstractC2275my.A0C(this.A00.A0A));
        if (retryScheduled) {
            return;
        }
        boolean retryScheduled2 = AbstractC2275my.A0E(this.A00.A0A);
        if (retryScheduled2) {
            return;
        }
        AbstractC2222m7.A05(this.A00.A0A);
    }
}
