package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0898Ci implements InterfaceC2478qL {
    public final /* synthetic */ C07405p A00;

    public C0898Ci(C07405p c07405p) {
        this.A00 = c07405p;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2478qL
    public final void AAP() {
        if (this.A00.A02 instanceof C07566f) {
            ((C07566f) this.A00.A02).A1q();
            C2301nO.A02(EnumC2300nN.A0o, null, ((D8) this.A00).A03.A37(), ((D8) this.A00).A05.A0A());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2478qL
    public final void ALH() {
        if (this.A00.A02 instanceof C07566f) {
            ((C07566f) this.A00.A02).A1u(this.A00.A0Q);
            C2301nO.A02(EnumC2300nN.A0o, null, ((D8) this.A00).A03.A37(), ((D8) this.A00).A05.A0A());
        }
        this.A00.A0v();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2478qL
    public final void ALX() {
        this.A00.A0n();
        if (this.A00.A02 instanceof C07566f) {
            ((C07566f) this.A00.A02).getAdDetailsView().setVisibility(8);
        }
    }
}
