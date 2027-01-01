package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.It, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1063It implements InterfaceC2050jH {
    public final /* synthetic */ AbstractC2029iw A00;

    public C1063It(AbstractC2029iw abstractC2029iw) {
        this.A00 = abstractC2029iw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2050jH
    public final View A7s(int i2) {
        return this.A00.A20(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2050jH
    public final int A7u(View view) {
        return this.A00.A1m(view) + ((C2030ix) view.getLayoutParams()).rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2050jH
    public final int A7v(View view) {
        return this.A00.A1j(view) - ((C2030ix) view.getLayoutParams()).leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2050jH
    public final int A9J() {
        return this.A00.A1e() - this.A00.A1c();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2050jH
    public final int A9K() {
        return this.A00.A1b();
    }
}
