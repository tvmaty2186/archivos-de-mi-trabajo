package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class HM implements InterfaceC2167lD {
    public final C2164lA A00;

    public HM(C2164lA c2164lA) {
        this.A00 = c2164lA;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
    public final Map<String, String> A69() {
        return C2226mB.A01(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
    public final Map<String, String> A7W() {
        return C2205lp.A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
    public final String A8x() {
        return C2205lp.A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
    public final String A8z() {
        return AbstractC2132kb.A00().A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2167lD
    public final boolean ABC() {
        return C2410pE.A00().A03();
    }
}
