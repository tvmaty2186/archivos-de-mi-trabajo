package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class I8 extends AbstractRunnableC2375od {
    public final /* synthetic */ I5 A00;
    public final /* synthetic */ C2331nt A01;

    public I8(I5 i5, C2331nt c2331nt) {
        this.A00 = i5;
        this.A01 = c2331nt;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2375od
    public final void A01() {
        if (this.A00.A01.A00() != null) {
            this.A00.A01.A00().onAdError(AbstractC2423pS.A00(this.A01));
        }
    }
}
