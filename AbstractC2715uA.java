package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2715uA {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.3t] */
    public static C06923t A00(final C2758ur c2758ur, final GT gt, final String str, final C07686r c07686r) {
        final boolean z = true;
        return new C07596i(c2758ur, gt, z, str, c07686r) { // from class: com.facebook.ads.redexgen.X.3t
            public ViewOnClickListenerC0953El A00;
            public C2383ol A01;
            public final InterfaceC2293nG A02 = this.A0I.A06().A02().A0A();
            public final GT A03;
            public final C07686r A04;
            public final String A05;
            public static final int A07 = (int) (AbstractC2454px.A02 * (-4.0f));
            public static final int A06 = (int) (AbstractC2454px.A02 * 6.0f);

            {
                this.A03 = gt;
                this.A05 = str;
                this.A04 = c07686r;
                this.A03.A1Q(this);
            }

            @Override // com.facebook.ads.redexgen.X.ED
            public void setupNativeCtaExtension(C2383ol c2383ol) {
                C1819fT c1819fTA33;
                this.A01 = c2383ol;
                int iA0O = C2272mv.A0O(this.A0I.A06());
                C1813fN c1813fNA01 = this.A03.A13().A31().A01();
                C1027Hi c1027HiA06 = this.A0I.A06();
                String strA1X = this.A03.A13().A1X();
                InterfaceC2293nG interfaceC2293nG = this.A02;
                InterfaceC2528r9 dummyListener = C2674tV.getDummyListener();
                C1608c2 c1608c2A0n = this.A04.A0n();
                C2486qT c2486qTA1E = this.A03.A1E();
                if (this.A03.A13() == null) {
                    c1819fTA33 = null;
                } else {
                    c1819fTA33 = this.A03.A13().A33();
                }
                this.A00 = new ViewOnClickListenerC0953El(c1027HiA06, strA1X, c1813fNA01, interfaceC2293nG, dummyListener, c1608c2A0n, c2486qTA1E, c1819fTA33);
                this.A00.setCta(c2383ol.A03().A0K(), this.A05, new HashMap());
                this.A03.A1Q(this.A00);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                if (iA0O == 1) {
                    layoutParams.addRule(12);
                    AbstractC2495qc.A0S(this.A00, A06, 5, c1813fNA01.A0A(false));
                    ((C07596i) this).A06.addView(this.A00, layoutParams);
                } else {
                    if (iA0O != 2) {
                        return;
                    }
                    layoutParams.addRule(3, ((C07596i) this).A06.getId());
                    int extensionVariant = A07;
                    layoutParams.setMargins(0, extensionVariant, 0, 0);
                    addView(this.A00, 0, layoutParams);
                    ((C07596i) this).A06.bringToFront();
                }
            }
        };
    }
}
