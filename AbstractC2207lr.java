package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2207lr {
    public static AbstractC07325h A00(final C2758ur c2758ur, int i2, final String str, final C0892Cc c0892Cc, int i3) {
        if (i2 == 1) {
            switch (i3) {
                case 1:
                    return new C06833k(c2758ur, str, c0892Cc);
                case 2:
                    return new C06813i(c2758ur, str, c0892Cc);
            }
        }
        return new AbstractC07325h(c2758ur, str, c0892Cc) { // from class: com.facebook.ads.redexgen.X.3j
            public static final int A00 = (int) (AbstractC2454px.A02 * 12.0f);

            @Override // com.facebook.ads.redexgen.X.AbstractC2754un
            public final boolean A03() {
                return false;
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC07325h, com.facebook.ads.redexgen.X.AbstractC2754un
            public final boolean A0H() {
                return false;
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC07325h
            public final void A1t(C1027Hi c1027Hi) {
                C2736uV titleDescContainer = getTitleDescContainer();
                titleDescContainer.setAlignment(3);
                RelativeLayout.LayoutParams adTitleAndDescriptionLayoutParams = new RelativeLayout.LayoutParams(-1, -2);
                adTitleAndDescriptionLayoutParams.addRule(8, getMediaContainer().getId());
                titleDescContainer.setLayoutParams(adTitleAndDescriptionLayoutParams);
                titleDescContainer.setPadding(A00, A00, A00, A00);
                AbstractC2495qc.A0V(titleDescContainer, getAdContextWrapper());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(3, getMediaContainer().getId());
                getCtaButton().setLayoutParams(layoutParams);
                addView(getMediaContainer());
                addView(titleDescContainer);
                addView(getCtaButton());
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC07325h
            public final void A1u(C1027Hi c1027Hi, InterfaceC2028iv interfaceC2028iv) {
            }
        };
    }
}
