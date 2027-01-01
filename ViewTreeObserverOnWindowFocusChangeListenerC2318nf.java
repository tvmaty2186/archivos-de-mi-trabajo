package com.facebook.ads.redexgen.X;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewTreeObserverOnWindowFocusChangeListenerC2318nf implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ GT A00;

    public ViewTreeObserverOnWindowFocusChangeListenerC2318nf(GT gt) {
        this.A00 = gt;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        if (z) {
            InterfaceC1709df interfaceC1709dfA0F = this.A00.A0h.A0F();
            if (AbstractC2572rr.A01(interfaceC1709dfA0F.getId())) {
                interfaceC1709dfA0F.A5E(EnumC2368oW.A04.name());
            }
        }
    }
}
