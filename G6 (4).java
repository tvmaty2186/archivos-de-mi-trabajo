package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G6 implements InterfaceC2475qI {
    public int A00;
    public final InterfaceC2475qI A01;

    public G6(InterfaceC2475qI interfaceC2475qI, int i2) {
        this.A01 = interfaceC2475qI;
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2475qI
    public final void AIL(String str) {
        if (this.A00 > 0) {
            this.A01.AIL(str);
            this.A00--;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2475qI
    public final void flush() {
        this.A01.flush();
    }
}
