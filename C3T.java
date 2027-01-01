package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C3T extends C06933u {
    public C07686r A00;
    public List<C2383ol> A01;

    public C3T(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A00 = new C07686r(this, 1, null, null, null);
    }

    public final void A27(C1608c2 c1608c2) {
        if (this.A00 != null) {
            this.A00.A0o(c1608c2);
        }
    }

    public C07686r getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0k(this.A01);
    }
}
