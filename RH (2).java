package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RH extends WT<RH> {
    public static String[] A0H = {"M", "eiCoMS0B1NS75IHdkKjmmSEk8V7XJo6R", "MHaFb4K7cS0D09ebPHFZEdXLD", "7", "H", "edZGWAqUUBsDDpq2lfAjvFAJjKauvcUn", "h8RIemLK21YaGGwPwjZOAzN", "bo2sNdf3z"};
    public final int A00;
    public final int A01;
    public final int A02;

    @MetaExoPlayerCustomization
    public final int A03;

    @MetaExoPlayerCustomization
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final C08098i A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    @MetaExoPlayerCustomization
    public RH(int i2, U8 u8, int i3, C08098i c08098i, int i4, String str, int i5, boolean z) {
        int requiredAdaptiveSupport;
        super(i2, u8, i3);
        this.A09 = c08098i;
        if (c08098i.A07) {
            requiredAdaptiveSupport = 24;
        } else {
            requiredAdaptiveSupport = 16;
        }
        this.A0A = c08098i.A06 && (i5 & requiredAdaptiveSupport) != 0;
        this.A0C = z && (super.A02.A0L == -1 || super.A02.A0L <= ((U1) c08098i).A06) && ((super.A02.A0A == -1 || super.A02.A0A <= ((U1) c08098i).A05) && ((super.A02.A01 == -1.0f || super.A02.A01 <= ((float) ((U1) c08098i).A04)) && (super.A02.A05 == -1 || super.A02.A05 <= ((U1) c08098i).A03)));
        this.A0D = z && (super.A02.A0L == -1 || super.A02.A0L >= ((U1) c08098i).A0A) && ((super.A02.A0A == -1 || super.A02.A0A >= ((U1) c08098i).A09) && ((super.A02.A01 == -1.0f || super.A02.A01 >= ((float) ((U1) c08098i).A08)) && (super.A02.A05 == -1 || super.A02.A05 >= ((U1) c08098i).A07)));
        this.A0E = C08088h.A0S(i4, false);
        int bestLanguageIndex = 0;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < c08098i.A0L.size(); i7++) {
            int iA02 = C08088h.A02(super.A02, c08098i.A0L.get(i7), false);
            if (iA02 > 0) {
                i6 = i7;
                bestLanguageIndex = iA02;
                break;
            }
        }
        this.A03 = i6;
        this.A04 = bestLanguageIndex;
        this.A00 = super.A02.A05;
        this.A02 = super.A02.A06();
        this.A06 = C08088h.A00(super.A02.A0E, ((U1) c08098i).A0D);
        this.A0B = super.A02.A0E == 0 || (super.A02.A0E & 1) != 0;
        this.A07 = C08088h.A02(super.A02, str, C08088h.A0K(str) == null);
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < c08098i.A0M.size(); i9++) {
            if (super.A02.A0W != null && super.A02.A0W.equals(c08098i.A0M.get(i9))) {
                i8 = i9;
                break;
            }
        }
        this.A05 = i8;
        this.A0G = PX.A02(i4) == 128;
        this.A0F = PX.A04(i4) == 64;
        this.A01 = C08088h.A07(super.A02.A0W);
        this.A08 = A00(i4, requiredAdaptiveSupport);
    }

    private int A00(int i2, int i3) {
        if ((super.A02.A0E & 16384) != 0 || !C08088h.A0S(i2, this.A09.A0B)) {
            return 0;
        }
        if (!this.A0C && !this.A09.A0C) {
            return 0;
        }
        if (C08088h.A0S(i2, false) && this.A0D) {
            boolean z = this.A0C;
            if (A0H[4].length() == 29) {
                throw new RuntimeException();
            }
            A0H[4] = "cQBv6Gw35";
            if (z && super.A02.A05 != -1 && !this.A09.A0N && !this.A09.A0O && (i2 & i3) != 0) {
                return 2;
            }
        }
        return 1;
    }

    @MetaExoPlayerCustomization
    public static int A01(RH rh, RH rh2) {
        AbstractC1383Vy abstractC1383VyA09 = AbstractC1383Vy.A01().A09(rh.A0E, rh2.A0E).A08(Integer.valueOf(rh.A03), Integer.valueOf(rh2.A03), AbstractC1363Vc.A03().A06()).A06(rh.A04, rh2.A04).A06(rh.A06, rh2.A06).A09(rh.A0B, rh2.A0B).A06(rh.A07, rh2.A07).A09(rh.A0C, rh2.A0C).A09(rh.A0D, rh2.A0D).A08(Integer.valueOf(rh.A05), Integer.valueOf(rh2.A05), AbstractC1363Vc.A03().A06()).A09(rh.A0G, rh2.A0G).A09(rh.A0F, rh2.A0F);
        if (rh.A0G && rh.A0F) {
            abstractC1383VyA09 = abstractC1383VyA09.A06(rh.A01, rh2.A01);
        }
        return abstractC1383VyA09.A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vc != com.google.common.collect.Ordering<java.lang.Integer> */
    public static int A02(RH rh, RH rh2) {
        AbstractC1363Vc abstractC1363VcA06;
        AbstractC1363Vc abstractC1363VcA07;
        if (!rh.A0C || !rh.A0E) {
            AbstractC1363Vc abstractC1363Vc = C08088h.A09;
            if (A0H[4].length() != 29) {
                String[] strArr = A0H;
                strArr[3] = "6";
                strArr[0] = "u";
                abstractC1363VcA06 = abstractC1363Vc.A06();
            } else {
                abstractC1363VcA06 = abstractC1363Vc.A06();
            }
        } else {
            abstractC1363VcA06 = C08088h.A09;
        }
        AbstractC1383Vy abstractC1383VyA01 = AbstractC1383Vy.A01();
        Integer numValueOf = Integer.valueOf(rh.A00);
        Integer numValueOf2 = Integer.valueOf(rh2.A00);
        C08098i c08098i = rh.A09;
        if (A0H[1].charAt(14) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr2 = A0H;
        strArr2[7] = "nzfXK0yQO";
        strArr2[2] = "LhwujyBI8CJgLxGyr3cmCtWqM";
        if (c08098i.A0O) {
            abstractC1363VcA07 = C08088h.A09.A06();
        } else {
            abstractC1363VcA07 = C08088h.A0A;
        }
        return abstractC1383VyA01.A08(numValueOf, numValueOf2, abstractC1363VcA07).A08(Integer.valueOf(rh.A02), Integer.valueOf(rh2.A02), abstractC1363VcA06).A08(Integer.valueOf(rh.A00), Integer.valueOf(rh2.A00), abstractC1363VcA06).A05();
    }

    public static int A05(List<RH> list, List<RH> list2) {
        return AbstractC1383Vy.A01().A08((RH) Collections.max(list, new Comparator() { // from class: com.facebook.ads.redexgen.X.WU
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RH.A01((RH) obj, (RH) obj2);
            }
        }), (RH) Collections.max(list2, new Comparator() { // from class: com.facebook.ads.redexgen.X.WU
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RH.A01((RH) obj, (RH) obj2);
            }
        }), new Comparator() { // from class: com.facebook.ads.redexgen.X.WU
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RH.A01((RH) obj, (RH) obj2);
            }
        }).A06(list.size(), list2.size()).A08((RH) Collections.max(list, new Comparator() { // from class: com.facebook.ads.redexgen.X.WV
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RH.A02((RH) obj, (RH) obj2);
            }
        }), (RH) Collections.max(list2, new Comparator() { // from class: com.facebook.ads.redexgen.X.WV
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RH.A02((RH) obj, (RH) obj2);
            }
        }), new Comparator() { // from class: com.facebook.ads.redexgen.X.WV
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RH.A02((RH) obj, (RH) obj2);
            }
        }).A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo> */
    public static AbstractC08239l<RH> A06(int i2, U8 u8, C08098i c08098i, int[] iArr, String str, int maxPixelsToRetainForViewport) {
        int iA03 = C08088h.A03(u8, ((U1) c08098i).A0F, ((U1) c08098i).A0E, c08098i.A0Q);
        C07034e c07034eA01 = AbstractC08239l.A01();
        for (int i3 = 0; i3 < u8.A01; i3++) {
            int iA06 = u8.A08(i3).A06();
            c07034eA01.A04(new RH(i2, u8, i3, c08098i, iArr[i3], str, maxPixelsToRetainForViewport, iA03 == Integer.MAX_VALUE || (iA06 != -1 && iA06 <= iA03)));
        }
        return c07034eA01.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.WT
    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
    public final boolean A09(RH rh) {
        return (this.A0A || N1.A1E(super.A02.A0W, ((WT) rh).A02.A0W)) && (this.A09.A05 || (this.A0G == rh.A0G && this.A0F == rh.A0F));
    }

    @Override // com.facebook.ads.redexgen.X.WT
    public final int A08() {
        return this.A08;
    }
}
