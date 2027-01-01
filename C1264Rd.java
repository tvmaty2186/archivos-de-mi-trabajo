package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1264Rd implements InterfaceC1395Wl {
    public long A00;
    public long A01;
    public C1264Rd A02;
    public C1394Wk A03;

    public C1264Rd(long j, int i2) {
        A02(j, i2);
    }

    public final int A00(long j) {
        return ((int) (j - this.A01)) + this.A03.A00;
    }

    public final C1264Rd A01() {
        this.A03 = null;
        C1264Rd c1264Rd = this.A02;
        this.A02 = null;
        return c1264Rd;
    }

    public final void A02(long j, int i2) {
        AbstractC1131Ln.A08(this.A03 == null);
        this.A01 = j;
        this.A00 = ((long) i2) + j;
    }

    public final void A03(C1394Wk c1394Wk, C1264Rd c1264Rd) {
        this.A03 = c1394Wk;
        this.A02 = c1264Rd;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1395Wl
    public final C1394Wk A7U() {
        return (C1394Wk) AbstractC1131Ln.A01(this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1395Wl
    public final C1264Rd ADT() {
        if (this.A02 == null || this.A02.A03 == null) {
            return null;
        }
        return this.A02;
    }
}
