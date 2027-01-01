package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KH extends AbstractRunnableC2388oq {
    public static String[] A03 = {"yrAoLlhy", "vjKRanDE0ikxU4tUHx1JmWQDvFUAaqx2", "G8wXLa7S", "9J53mmPk6os8gDVcVJiXfdfZJDEQMT6X", "kfMskHW9TbZqzkqhamfHgTOsKT3rM1iE", "Mg52vw4TxXqfT32sREgq1aGh5Zqj2TwE", "nRFH5QMgskhjbVKjSOKCK9T059kaNprb", "vKZwNFsd8PUl35Ni"};
    public final /* synthetic */ C1134Lq A00;
    public final /* synthetic */ C1851fz A01;
    public final /* synthetic */ C07817e A02;

    public KH(C07817e c07817e, C1851fz c1851fz, C1134Lq c1134Lq) {
        this.A02 = c07817e;
        this.A01 = c1851fz;
        this.A00 = c1134Lq;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        this.A02.A0S(this.A01);
        this.A02.A0P(this.A00);
        this.A02.A00 = null;
        C2331nt c2331ntA00 = C2331nt.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0F().A6F(c2331ntA00.A03().getErrorCode(), c2331ntA00.A04());
        if (this.A02.A07 != null) {
            AbstractC1778eo abstractC1778eo = this.A02.A07;
            if (A03[2].length() == 26) {
                throw new RuntimeException();
            }
            A03[2] = "dFgz35Aa9EKDn";
            abstractC1778eo.A0G(c2331ntA00);
        }
    }
}
