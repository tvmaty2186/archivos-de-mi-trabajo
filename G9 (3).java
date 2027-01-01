package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G9 implements InterfaceC2475qI {
    public int A00;
    public final InterfaceC2475qI A01;
    public final InterfaceC2475qI A02;

    public G9(InterfaceC2475qI interfaceC2475qI, int i2, InterfaceC2475qI interfaceC2475qI2) {
        this.A01 = interfaceC2475qI;
        this.A00 = i2;
        this.A02 = interfaceC2475qI2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2475qI
    public final void AIL(String str) {
        if (this.A00 > 0) {
            this.A01.AIL(str);
            this.A01.flush();
            this.A00--;
            return;
        }
        this.A02.AIL(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2475qI
    public final void flush() {
        this.A02.flush();
    }
}
