package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KJ extends AbstractRunnableC2388oq {
    public final /* synthetic */ KI A00;
    public final /* synthetic */ C2331nt A01;

    public KJ(KI ki, C2331nt c2331nt) {
        this.A00 = ki;
        this.A01 = c2331nt;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        this.A00.A0B.A0F().A6F(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A07 != null) {
            this.A00.A07.A0G(this.A01);
        }
    }
}
