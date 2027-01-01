package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1019Ha extends AbstractRunnableC2388oq {
    public final /* synthetic */ C1026Hh A00;

    public C1019Ha(C1026Hh c1026Hh) {
        this.A00 = c1026Hh;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() throws Throwable {
        for (C2190la c2190la : C2189lZ.A02()) {
            C2189lZ.A0A(this.A00, c2190la.A02(), c2190la.A00(), c2190la.A01(), false);
        }
        C2189lZ.A02().clear();
    }
}
