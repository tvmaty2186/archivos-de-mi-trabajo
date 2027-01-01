package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G5 implements InterfaceC2475qI {
    public final C2474qH A00;
    public final InterfaceC2475qI A01;

    public G5(InterfaceC2475qI interfaceC2475qI, int i2, int i3) {
        this.A01 = interfaceC2475qI;
        this.A00 = new C2474qH(i2, i3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2475qI
    public final void AIL(String str) {
        this.A00.A04(str);
        if (this.A00.A02() != null && AbstractC2477qK.A08(this.A00)) {
            this.A01.AIL(this.A00.A02());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2475qI
    public final void flush() {
        this.A00.A03();
        while (this.A00.A02() != null) {
            if (AbstractC2477qK.A08(this.A00)) {
                this.A01.AIL(this.A00.A02());
            }
            this.A00.A03();
        }
    }
}
