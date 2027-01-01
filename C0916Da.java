package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0916Da implements InterfaceC2438ph {
    public final /* synthetic */ C6C A00;

    public C0916Da(C6C c6c) {
        this.A00 = c6c;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2438ph
    public final void AET() {
        this.A00.A0U.AEd(this.A00.A0K);
        this.A00.A0U.AE6();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2438ph
    public final void AGb(float f) {
        int i2;
        float totalForce = (this.A00.A0K - f) + (this.A00.A0i ? 0 : this.A00.A0X.getDuration());
        if (this.A00.A0i) {
            i2 = this.A00.A0K;
        } else {
            i2 = this.A00.A0J;
        }
        float seenTime = i2;
        this.A00.A0U.ALx(totalForce / seenTime);
    }
}
