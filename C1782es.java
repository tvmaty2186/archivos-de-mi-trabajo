package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.es, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1782es {
    public static InterfaceC1777en A00;

    public final InterfaceC1777en A00(final C1027Hi c1027Hi, AdPlacementType adPlacementType) {
        if (A00 != null) {
            return A00;
        }
        switch (C1781er.A00[adPlacementType.ordinal()]) {
            case 1:
                return new C07947r();
            case 2:
                if (C2272mv.A1O(c1027Hi)) {
                    return new C07937q();
                }
                return new C07947r();
            case 3:
                return new C1134Lq();
            case 4:
                return new C1125Lh(c1027Hi);
            case 5:
                return new C1125Lh(c1027Hi) { // from class: com.facebook.ads.redexgen.X.7p
                    @Override // com.facebook.ads.redexgen.X.C1125Lh, com.facebook.ads.redexgen.X.InterfaceC1777en
                    public final AdPlacementType A9N() {
                        return AdPlacementType.NATIVE_BANNER;
                    }
                };
            case 6:
                return new C07897m();
            default:
                return null;
        }
    }
}
