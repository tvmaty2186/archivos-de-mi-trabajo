package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0989Fw implements InterfaceC2073je {
    public final /* synthetic */ C0986Ft A00;

    public C0989Fw(C0986Ft c0986Ft) {
        this.A00 = c0986Ft;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2073je
    public final boolean AAw() {
        if (this.A00.A0G.canGoBack()) {
            this.A00.A0G.goBack();
            return true;
        }
        return false;
    }
}
