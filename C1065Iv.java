package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Iv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1065Iv implements InterfaceC1989iG {
    public final /* synthetic */ C7O A00;

    public C1065Iv(C7O c7o) {
        this.A00 = c7o;
    }

    private final void A00(C1990iH c1990iH) {
        switch (c1990iH.A00) {
            case 1:
                this.A00.A06.A2i(this.A00, c1990iH.A02, c1990iH.A01);
                break;
            case 2:
                this.A00.A06.A2j(this.A00, c1990iH.A02, c1990iH.A01);
                break;
            case 4:
                this.A00.A06.A2l(this.A00, c1990iH.A02, c1990iH.A01, c1990iH.A03);
                break;
            case 8:
                this.A00.A06.A2k(this.A00, c1990iH.A02, c1990iH.A01, 1);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1989iG
    public final AbstractC2047jE A79(int i2) {
        AbstractC2047jE abstractC2047jEA1J = this.A00.A1J(i2, true);
        if (abstractC2047jEA1J == null || this.A00.A01.A0K(abstractC2047jEA1J.A0H)) {
            return null;
        }
        return abstractC2047jEA1J;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1989iG
    public final void ADE(int i2, int i3, Object obj) {
        this.A00.A1j(i2, i3, obj);
        this.A00.A0H = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1989iG
    public final void ADc(int i2, int i3) {
        this.A00.A1g(i2, i3);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1989iG
    public final void ADd(int i2, int i3) {
        this.A00.A1h(i2, i3);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1989iG
    public final void ADe(int i2, int i3) {
        this.A00.A1k(i2, i3, true);
        this.A00.A0G = true;
        this.A00.A0s.A00 += i3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1989iG
    public final void ADf(int i2, int i3) {
        this.A00.A1k(i2, i3, false);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1989iG
    public final void AEg(C1990iH c1990iH) {
        A00(c1990iH);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1989iG
    public final void AEi(C1990iH c1990iH) {
        A00(c1990iH);
    }
}
