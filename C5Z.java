package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C5Z extends BR {
    public int A00;
    public C1841fp A01;
    public boolean A02;
    public final AbstractC2241mQ<C5Y> A03;
    public final AbstractC2241mQ<C5W> A04;
    public final AbstractC2241mQ<BF> A05;
    public final AbstractC2241mQ<C5V> A06;
    public final AbstractC2241mQ<BA> A07;
    public final AbstractC2241mQ<B8> A08;
    public final AbstractC2241mQ<B7> A09;
    public final AbstractC2241mQ<B2> A0A;
    public final AbstractC2241mQ<B1> A0B;
    public final C0868Be A0C;
    public final BC A0D;
    public final B3 A0E;

    public C5Z(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, C0868Be c0868Be, String str) {
        this(c1027Hi, interfaceC2293nG, c0868Be, str, 0, 0, false, null, null);
    }

    public C5Z(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, C0868Be c0868Be, String str, int i2, int i3, boolean z, Bundle bundle, Map<String, String> map) {
        super(c1027Hi, interfaceC2293nG, c0868Be, str, !c0868Be.A0n(), i2, i3, z, bundle, map, new BQ(c1027Hi, c0868Be));
        this.A0E = new B3() { // from class: com.facebook.ads.redexgen.X.5a
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC2241mQ
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(B4 b4) {
                this.A00.A0f();
            }
        };
        this.A08 = new C0865Bb(this);
        this.A04 = new C0864Ba(this);
        this.A05 = new BZ(this);
        this.A06 = new BY(this);
        this.A03 = new BX(this);
        this.A07 = new BW(this);
        this.A0A = new BV(this);
        this.A0B = new BU(this);
        this.A09 = new C0867Bd(this);
        this.A0D = new BC() { // from class: com.facebook.ads.redexgen.X.5b
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC2241mQ
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(BD bd) {
                this.A00.A00 = this.A00.A0C.getDuration();
            }
        };
        this.A02 = false;
        this.A0C = c0868Be;
        this.A0C.getEventBus().A03(this.A0E, this.A06, this.A08, this.A05, this.A04, this.A03, this.A07, this.A0A, this.A0B, this.A0D, this.A09);
        if (C2272mv.A2x(c1027Hi)) {
            this.A01 = new C1841fp(c0868Be, str, z, null);
        }
    }

    public C5Z(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, C0868Be c0868Be, String str, Bundle bundle, Map<String, String> extraParams) {
        this(c1027Hi, interfaceC2293nG, c0868Be, str, 0, 0, false, bundle, extraParams);
    }

    @Override // com.facebook.ads.redexgen.X.BR
    public final void A0n(EnumC1802fC enumC1802fC, Map<String, String> params) {
        super.A0n(enumC1802fC, params);
        if (this.A01 != null && enumC1802fC == EnumC1802fC.A09) {
            params.putAll(this.A01.A06());
        }
    }

    public final void A0p() {
        C0866Bc c0866Bc = new C0866Bc(this);
        if (this.A0C.A0r()) {
            ExecutorC2488qV.A00(c0866Bc);
        } else {
            this.A0C.getStateHandler().post(c0866Bc);
        }
    }
}
