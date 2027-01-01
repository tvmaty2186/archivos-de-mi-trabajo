package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2583s2 extends View {

    @Nullable
    public InterfaceC2582s1 A00;

    public C2583s2(C1027Hi c1027Hi, InterfaceC2582s1 interfaceC2582s1) {
        super(c1027Hi);
        this.A00 = interfaceC2582s1;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        InterfaceC2582s1 interfaceC2582s1 = this.A00;
    }
}
