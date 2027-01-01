package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class LR implements InterfaceC1846fu {
    public final /* synthetic */ C07897m A00;

    public LR(C07897m c07897m) {
        this.A00 = c07897m;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1846fu
    public final void AGK(AdError adError) {
        this.A00.A01.AGw(this.A00, adError);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1846fu
    public final void AGL() {
        this.A00.A0C.set(true);
        this.A00.A01.AGt(this.A00);
    }
}
