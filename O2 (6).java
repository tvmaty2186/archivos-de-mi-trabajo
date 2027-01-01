package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class O2 implements InterfaceC1662cu {
    public VC A00;
    public C1161Ms A01;
    public ZP A02;

    public O2(String str) {
        this.A00 = new C1098Ke().A11(str).A14();
    }

    @EnsuresNonNull
    private void A00() {
        AbstractC1131Ln.A02(this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1662cu
    public final void A5j(C1153Mk c1153Mk) {
        A00();
        long jA03 = this.A01.A03();
        long jA04 = this.A01.A04();
        if (jA03 == C.TIME_UNSET || jA04 == C.TIME_UNSET) {
            return;
        }
        if (jA04 != this.A00.A0M) {
            this.A00 = this.A00.A07().A0s(jA04).A14();
            this.A02.A7E(this.A00);
        }
        int iA07 = c1153Mk.A07();
        this.A02.AK9(c1153Mk, iA07);
        this.A02.AKC(jA03, 1, iA07, 0, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1662cu
    public final void AAo(C1161Ms c1161Ms, InterfaceC1453Yw interfaceC1453Yw, C1670d2 c1670d2) {
        this.A01 = c1161Ms;
        c1670d2.A05();
        this.A02 = interfaceC1453Yw.ALm(c1670d2.A03(), 5);
        this.A02.A7E(this.A00);
    }
}
