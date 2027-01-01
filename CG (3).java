package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CG implements InterfaceC2817vo {
    public final /* synthetic */ C2259mi A00;

    public CG(C2259mi c2259mi) {
        this.A00 = c2259mi;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2817vo
    public final void ALu(int i2) {
        if (this.A00.A0D != null) {
            this.A00.A0D.setCurrentPosition(i2);
        }
        if (this.A00.A0F == null || !this.A00.A0M) {
            return;
        }
        this.A00.A0F.A05(i2);
    }
}
