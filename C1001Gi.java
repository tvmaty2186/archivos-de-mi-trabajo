package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1001Gi implements InterfaceC2686th {
    public final /* synthetic */ C0998Gf A00;

    public C1001Gi(C0998Gf c0998Gf) {
        this.A00 = c0998Gf;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2686th
    public final void AFA(C2685tg c2685tg) {
        this.A00.A0G.set(c2685tg.A00() != null);
        if (this.A00.A0H.get() && this.A00.A05 != null) {
            this.A00.A05.AGG(c2685tg.A00() != null);
        }
    }
}
