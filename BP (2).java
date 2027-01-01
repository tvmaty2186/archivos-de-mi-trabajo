package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class BP extends RelativeLayout implements InterfaceC1732e3 {
    public C0868Be A00;

    public BP(C1027Hi c1027Hi) {
        super(c1027Hi);
    }

    public BP(C1027Hi c1027Hi, AttributeSet attributeSet, int i2) {
        super(c1027Hi, attributeSet, i2);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1732e3
    public final void ABd(C0868Be c0868Be) {
        this.A00 = c0868Be;
        A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1732e3
    public final void ALp(C0868Be c0868Be) {
        A08();
        this.A00 = null;
    }

    public C0868Be getVideoView() {
        return this.A00;
    }
}
