package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0873Bj implements InterfaceC1838fm {
    public final C1027Hi A01;
    public final InterfaceC2293nG A02;
    public final C1841fp A03;
    public final C0868Be A04;
    public final String A07;
    public final BG A06 = new BG() { // from class: com.facebook.ads.redexgen.X.5d
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.X.AbstractC2241mQ
        /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C5W c5w) {
            if (this.A00.A00) {
                return;
            }
            this.A00.A01.A0F().AKK();
            this.A00.A08();
        }
    };
    public final BM A05 = new BM() { // from class: com.facebook.ads.redexgen.X.5c
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.X.AbstractC2241mQ
        /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C5Y c5y) {
            if (!this.A00.A00) {
                this.A00.A01.A0F().AKI();
                this.A00.A08();
            }
            this.A00.A00 = true;
        }
    };
    public boolean A00 = false;

    public C0873Bj(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, C0868Be c0868Be, String str, boolean z, BR br, Map<String, String> extraParams) {
        this.A01 = c1027Hi;
        this.A02 = interfaceC2293nG;
        this.A07 = str;
        this.A04 = c0868Be;
        this.A03 = new C1841fp(c0868Be, str, z, extraParams);
        if (C2272mv.A2B(this.A01)) {
            this.A01.A0F().AKF();
            br.A0m(this);
        } else {
            this.A01.A0F().AKG();
            this.A04.getEventBus().A03(this.A06, this.A05);
        }
    }

    public final void A07() {
        C0874Bk c0874Bk = new C0874Bk(this);
        if (this.A04.A0r()) {
            ExecutorC2488qV.A00(c0874Bk);
        } else {
            this.A04.getStateHandler().post(c0874Bk);
        }
    }

    public final synchronized void A08() {
        if (!this.A00) {
            this.A02.ACo(this.A07, this.A03.A06());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1838fm
    public final void AFo() {
        this.A01.A0F().AKJ();
        A08();
    }
}
