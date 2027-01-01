package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KB extends AbstractRunnableC2388oq {
    public final /* synthetic */ C07897m A00;
    public final /* synthetic */ C1851fz A01;
    public final /* synthetic */ C07777a A02;

    public KB(C07777a c07777a, C1851fz c1851fz, C07897m c07897m) {
        this.A02 = c07777a;
        this.A01 = c1851fz;
        this.A00 = c07897m;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        this.A02.A0S(this.A01);
        this.A02.A0P(this.A00);
        this.A02.A00 = null;
        AdErrorType adErrorType = AdErrorType.RV_AD_TIMEOUT;
        this.A02.A0B.A0F().A6F(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
        if (this.A02.A07 != null) {
            this.A02.A07.A0G(new C2331nt(adErrorType, ""));
        }
    }
}
