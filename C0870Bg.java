package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0870Bg extends AbstractRunnableC2388oq {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C0868Be A02;

    public C0870Bg(C0868Be c0868Be, int i2, int i3) {
        this.A02 = c0868Be;
        this.A00 = i2;
        this.A01 = i3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        this.A02.A0C.A02(new BA(this.A00, this.A01));
    }
}
