package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JU implements InterfaceC1900gn {
    public Drawable A00;
    public final /* synthetic */ C1899gm A01;

    public JU(C1899gm c1899gm) {
        this.A01 = c1899gm;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1900gn
    public final Drawable A7o() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1900gn
    public final C1899gm A7p() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1900gn
    public final boolean A9T() {
        return this.A01.getPreventCornerOverlap();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1900gn
    public final boolean AA4() {
        return this.A01.getUseCompatPadding();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1900gn
    public final void AKc(Drawable drawable) {
        this.A00 = drawable;
        this.A01.setBackgroundDrawable(drawable);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1900gn
    public final void AL3(int i2, int i3, int i4, int i5) {
        this.A01.A05.set(i2, i3, i4, i5);
        super/*android.widget.FrameLayout*/.setPadding(this.A01.A04.left + i2, this.A01.A04.top + i3, this.A01.A04.right + i4, this.A01.A04.bottom + i5);
    }
}
