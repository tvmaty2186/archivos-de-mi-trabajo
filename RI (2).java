package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RI extends WT<RI> implements Comparable<RI> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A01(List<RI> list, List<RI> list2) {
        return list.get(0).compareTo(list2.get(0));
    }

    public RI(int i2, U8 u8, int i3, C08098i c08098i, int i4, String str) {
        List<String> listA03;
        super(i2, u8, i3);
        int i5 = 0;
        this.A08 = C08088h.A0S(i4, false);
        int i6 = super.A02.A0H & (~((U1) c08098i).A00);
        this.A06 = (i6 & 1) != 0;
        this.A07 = (i6 & 2) != 0;
        int i7 = Integer.MAX_VALUE;
        int bestLanguageScore = 0;
        if (c08098i.A0K.isEmpty()) {
            listA03 = XR.A03("");
        } else {
            listA03 = c08098i.A0K;
        }
        for (int bestLanguageIndex = 0; bestLanguageIndex < listA03.size(); bestLanguageIndex++) {
            int iA02 = C08088h.A02(super.A02, listA03.get(bestLanguageIndex), c08098i.A0P);
            if (iA02 > 0) {
                i7 = bestLanguageIndex;
                bestLanguageScore = iA02;
                break;
            }
        }
        this.A00 = i7;
        this.A01 = bestLanguageScore;
        this.A02 = C08088h.A00(super.A02.A0E, ((U1) c08098i).A0C);
        this.A05 = (super.A02.A0E & 1088) != 0;
        this.A03 = C08088h.A02(super.A02, str, C08088h.A0K(str) == null);
        boolean z = this.A01 > 0 || (c08098i.A0K.isEmpty() && this.A02 > 0) || this.A06 || (this.A07 && this.A03 > 0);
        if (C08088h.A0S(i4, c08098i.A0B) && z) {
            i5 = 1;
        }
        this.A04 = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(RI ri) {
        AbstractC1383Vy abstractC1383VyA06 = AbstractC1383Vy.A01().A09(this.A08, ri.A08).A08(Integer.valueOf(this.A00), Integer.valueOf(ri.A00), AbstractC1363Vc.A03().A06()).A06(this.A01, ri.A01).A06(this.A02, ri.A02).A09(this.A06, ri.A06).A08(Boolean.valueOf(this.A07), Boolean.valueOf(ri.A07), this.A01 == 0 ? AbstractC1363Vc.A03() : AbstractC1363Vc.A03().A06()).A06(this.A03, ri.A03);
        if (this.A02 == 0) {
            abstractC1383VyA06 = abstractC1383VyA06.A0A(this.A05, ri.A05);
        }
        return abstractC1383VyA06.A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4e != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TextTrackInfo> */
    public static AbstractC08239l<RI> A02(int i2, U8 u8, C08098i c08098i, int[] iArr, String str) {
        C07034e c07034eA01 = AbstractC08239l.A01();
        for (int i3 = 0; i3 < u8.A01; i3++) {
            c07034eA01.A04(new RI(i2, u8, i3, c08098i, iArr[i3], str));
        }
        return c07034eA01.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.WT
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final boolean A09(RI ri) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.WT
    public final int A08() {
        return this.A04;
    }
}
