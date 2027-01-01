package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Timeline;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1392Wi {
    public InterfaceC1391Wh A00;
    public InterfaceC1402Ws A01;

    public abstract boolean A0Y();

    public abstract C1393Wj A0b(InterfaceC1222Pe[] interfaceC1222PeArr, RY ry, C1271Rk c1271Rk, Timeline timeline) throws AnonymousClass96;

    public abstract void A0c(Object obj);

    public final InterfaceC1402Ws A00() {
        return (InterfaceC1402Ws) AbstractC1131Ln.A02(this.A01);
    }

    public final void A01() {
        if (this.A00 != null) {
            this.A00.AHM();
        }
    }

    public final void A02(InterfaceC1391Wh interfaceC1391Wh, InterfaceC1402Ws interfaceC1402Ws) {
        this.A00 = interfaceC1391Wh;
        this.A01 = interfaceC1402Ws;
    }
}
