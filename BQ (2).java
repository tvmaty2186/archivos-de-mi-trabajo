package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class BQ implements InterfaceC1744eF {
    public final View A00;
    public final C1027Hi A01;

    public BQ(C1027Hi c1027Hi, View view) {
        this.A01 = c1027Hi;
        this.A00 = view;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1744eF
    public final double AA9() {
        C1606c0 result = C1608c2.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}
