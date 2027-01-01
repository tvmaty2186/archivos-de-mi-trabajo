package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C7 implements InterfaceC2686th {
    public final WeakReference<AbstractC07325h> A00;

    public C7(AbstractC07325h abstractC07325h) {
        this.A00 = new WeakReference<>(abstractC07325h);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2686th
    public final void AFA(C2685tg c2685tg) {
        AbstractC07325h cardLayout = this.A00.get();
        if (cardLayout != null) {
            cardLayout.A1r();
        }
    }
}
