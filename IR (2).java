package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class IR extends AbstractRunnableC2375od {
    public final /* synthetic */ IM A00;
    public final /* synthetic */ C2331nt A01;

    public IR(IM im, C2331nt c2331nt) {
        this.A00 = im;
        this.A01 = c2331nt;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2375od
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onError(this.A00.A01.A07(), AbstractC2423pS.A00(this.A01));
        }
    }
}
