package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnApplyWindowInsetsListenerC1947hZ implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ InterfaceC1933hL A00;
    public final /* synthetic */ C3N A01;

    public ViewOnApplyWindowInsetsListenerC1947hZ(C3N c3n, InterfaceC1933hL interfaceC1933hL) {
        this.A01 = c3n;
        this.A00 = interfaceC1933hL;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C1965hs compatInsets = this.A00.ADs(view, C1965hs.A00(windowInsets));
        return (WindowInsets) C1965hs.A01(compatInsets);
    }
}
