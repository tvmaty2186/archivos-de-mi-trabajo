package com.facebook.ads.redexgen.X;

import java.io.File;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class NO implements InterfaceC1684dG<File> {
    @Override // com.facebook.ads.redexgen.X.InterfaceC1684dG
    public final C1683dF<File> A4N(File file, InterfaceC1702dY interfaceC1702dY) {
        if (file.exists()) {
            return new C1683dF<>(true, file);
        }
        return new C1683dF<>(false, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1684dG
    public final void A5m(File file, InterfaceC1702dY interfaceC1702dY) {
    }
}
