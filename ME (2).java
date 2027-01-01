package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ME extends AbstractRunnableC2388oq {
    public final /* synthetic */ C1784eu A00;

    public ME(C1784eu c1784eu) {
        this.A00 = c1784eu;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        this.A00.A07();
        this.A00.A02.A06();
        this.A00.A05.countDown();
    }
}
