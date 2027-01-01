package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C3N extends C3P {
    @Override // com.facebook.ads.redexgen.X.C1948ha
    public final C1965hs A07(View view, C1965hs c1965hs) {
        WindowInsets result = (WindowInsets) C1965hs.A01(c1965hs);
        WindowInsets unwrapped = view.dispatchApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C1965hs.A00(result);
    }

    @Override // com.facebook.ads.redexgen.X.C1948ha
    public final C1965hs A08(View view, C1965hs c1965hs) {
        WindowInsets result = (WindowInsets) C1965hs.A01(c1965hs);
        WindowInsets unwrapped = view.onApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C1965hs.A00(result);
    }

    @Override // com.facebook.ads.redexgen.X.C1948ha
    public final void A0A(View view) {
        view.stopNestedScroll();
    }

    @Override // com.facebook.ads.redexgen.X.C1948ha
    public final void A0E(View view, InterfaceC1933hL interfaceC1933hL) {
        if (interfaceC1933hL == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC1947hZ(this, interfaceC1933hL));
        }
    }
}
