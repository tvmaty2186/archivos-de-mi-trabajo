package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0914Cy implements InterfaceC2073je {
    public final /* synthetic */ C07475w A00;

    public C0914Cy(C07475w c07475w) {
        this.A00 = c07475w;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2073je
    public final boolean AAw() {
        if (!this.A00.A0A.get()) {
            return true;
        }
        if (((D8) this.A00).A03.A3J() && ((D8) this.A00).A09.getToolbarActionMode() == 8) {
            return true;
        }
        return this.A00.A0t();
    }
}
