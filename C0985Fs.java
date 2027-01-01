package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0985Fs extends AbstractC2034j1 {
    public final /* synthetic */ C06933u A00;

    public C0985Fs(C06933u c06933u) {
        this.A00 = c06933u;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2034j1
    public final void A0P(C7O c7o, int i2) {
        InterfaceC2535rG interfaceC2535rG;
        super.A0P(c7o, i2);
        J7 linearLayoutManager = this.A00.getLayoutManager();
        int scrollPosition = linearLayoutManager.A38();
        AbstractC2017ik adapter = this.A00.getAdapter();
        if (scrollPosition < 0 || adapter == null || scrollPosition >= adapter.A0B() || !(c7o.A1H(scrollPosition) instanceof InterfaceC2535rG) || (interfaceC2535rG = (InterfaceC2535rG) c7o.A1H(scrollPosition)) == null) {
            return;
        }
        interfaceC2535rG.AKX();
    }
}
