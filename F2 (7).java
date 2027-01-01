package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class F2 extends AbstractC2017ik<CY> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC2528r9 A03;
    public C1608c2 A04;
    public String A05;
    public List<C2383ol> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final LA A08;
    public final C2155kz A09;
    public final C1027Hi A0A;
    public final InterfaceC2293nG A0B;
    public final GT A0C;
    public final C2486qT A0D;
    public final C07686r A0E;
    public final C0850Am A0F;

    public F2(C1027Hi c1027Hi, List<C2383ol> list, LA la, InterfaceC2293nG interfaceC2293nG, GT gt, InterfaceC2528r9 interfaceC2528r9, String str, C07686r c07686r, C0850Am c0850Am) {
        this.A0A = c1027Hi;
        this.A0B = interfaceC2293nG;
        this.A0C = gt;
        this.A09 = gt.A14();
        this.A04 = gt.A1G();
        this.A0D = gt.A1E();
        this.A03 = interfaceC2528r9;
        this.A08 = la;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c07686r;
        this.A0F = c0850Am;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final CY A0F(ViewGroup viewGroup, int i2) {
        return new CY(AbstractC2715uA.A00(new C2757uq(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0R(this.A0F).A0N(this.A0C).A0U(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A33());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void A0M(CY cy, int i2) {
        C2383ol c2383ol = this.A06.get(i2);
        cy.A0x(this.A04);
        cy.A0w(c2383ol, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    public final int A0B() {
        return this.A06.size();
    }

    public final void A0Q(int i2, int i3, int i4) {
        boolean needsUpdate = i2 != this.A00;
        this.A00 = i2;
        this.A02 = i3;
        this.A01 = i4;
        if (needsUpdate) {
            A0G();
        }
    }

    public final void A0R(C1608c2 c1608c2) {
        this.A04 = c1608c2;
    }
}
