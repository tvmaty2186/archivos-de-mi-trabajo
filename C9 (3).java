package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C9 extends AbstractC2017ik<C1> {
    public final int A00;
    public final SparseBooleanArray A01;
    public final LA A02;
    public final C2155kz A03;
    public final C1027Hi A04;
    public final InterfaceC2293nG A05;
    public final C2486qT A06;
    public final AbstractC2521r2 A07;
    public final InterfaceC2528r9 A08;
    public final C0892Cc A09;
    public final C1608c2 A0A;
    public final String A0B;
    public final List<InterfaceC2028iv> A0C;

    public C9(C1027Hi c1027Hi, LA la, InterfaceC2293nG interfaceC2293nG, C2155kz c2155kz, C1608c2 c1608c2, C2486qT c2486qT, InterfaceC2528r9 interfaceC2528r9, String str, int i2, C0892Cc c0892Cc, AbstractC2521r2 abstractC2521r2, List<InterfaceC2028iv> list, SparseBooleanArray sparseBooleanArray) {
        this.A04 = c1027Hi;
        this.A05 = interfaceC2293nG;
        this.A03 = c2155kz;
        this.A0A = c1608c2;
        this.A06 = c2486qT;
        this.A08 = interfaceC2528r9;
        this.A02 = la;
        this.A00 = i2;
        this.A0B = str;
        this.A09 = c0892Cc;
        this.A07 = abstractC2521r2;
        this.A0C = list;
        this.A01 = sparseBooleanArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C1 A0F(ViewGroup viewGroup, int i2) {
        return new C1(AbstractC2207lr.A00(new C2757uq(this.A04, this.A05, this.A08, this.A02, null, this.A0A, this.A06).A0P(this.A07).A0U(), this.A00, this.A0B, this.A09, i2), this.A01, this.A0A, this.A04, this.A02.A33(), this.A02.A39().size() > 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void A0M(C1 c1, int i2) {
        c1.A0w(this.A0C.get(i2), i2, this.A05, this.A03, this.A06, this.A0B);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    public final int A0B() {
        return this.A0C.size();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2017ik
    public final int A0C(int i2) {
        return this.A0C.get(i2).A97();
    }
}
