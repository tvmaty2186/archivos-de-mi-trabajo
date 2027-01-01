package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class M9 implements InterfaceC2119kO {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C07947r A01;
    public final /* synthetic */ C07947r A02;
    public final /* synthetic */ C2215lz A03;

    public M9(C07947r c07947r, int i2, C2215lz c2215lz, C07947r c07947r2) {
        this.A01 = c07947r;
        this.A00 = i2;
        this.A03 = c2215lz;
        this.A02 = c07947r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2119kO
    public final void ADt() {
        this.A01.A0C(this.A00, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2119kO
    public final void ADu() {
        this.A01.A00.AFQ(this.A02, C2331nt.A00(AdErrorType.NO_FILL));
    }
}
