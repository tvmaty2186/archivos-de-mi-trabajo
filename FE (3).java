package com.facebook.ads.redexgen.X;

import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class FE extends AbstractC2593sC {
    public static final int A03 = (int) (AbstractC2454px.A02 * 8.0f);
    public final RelativeLayout A00;
    public final C1888ga A01;
    public final C1027Hi A02;

    public FE(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, String str, C1825fZ c1825fZ, InterfaceC2529rA interfaceC2529rA, InterfaceC2528r9 interfaceC2528r9) {
        super(c1027Hi, interfaceC2293nG, str, c1825fZ, interfaceC2529rA, interfaceC2528r9);
        this.A02 = c1027Hi;
        this.A01 = AbstractC1889gb.A00(c1027Hi.A02());
        this.A00 = new RelativeLayout(getContext());
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        AbstractC2495qc.A0O(this.A00, -1728053248);
        if (C2272mv.A2d(c1027Hi)) {
            this.A00.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.sH
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A0T(view);
                }
            });
        }
    }

    public static RelativeLayout.LayoutParams A00(boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A01() {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0O() {
        C1892ge c1892geA0A = this.A01.A0A();
        C2608sR c2608sR = new C2608sR(this.A02);
        AbstractC2495qc.A0H(1119, c2608sR);
        c2608sR.setInfo(EnumC2506qn.HIDE_AD, this.A01.A0H(), this.A01.A0G());
        c2608sR.setOnClickListener(new ViewOnClickListenerC2599sI(this));
        C1892ge c1892geA0B = this.A01.A0B();
        C2608sR c2608sR2 = new C2608sR(this.A02);
        AbstractC2495qc.A0H(1120, c2608sR2);
        c2608sR2.setInfo(EnumC2506qn.REPORT_AD, this.A01.A0L(), this.A01.A0K());
        c2608sR2.setOnClickListener(new ViewOnClickListenerC2600sJ(this));
        C2608sR c2608sR3 = new C2608sR(this.A02);
        AbstractC2495qc.A0H(1121, c2608sR3);
        c2608sR3.setInfo(EnumC2506qn.AD_CHOICES_ICON, this.A01.A0M(), "");
        c2608sR3.setOnClickListener(new ViewOnClickListenerC2601sK(this));
        LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A03 * 2, A03, A03 * 2, A03);
        AbstractC2495qc.A0O(linearLayout, -1);
        if (!c1892geA0A.A05().isEmpty()) {
            linearLayout.addView(c2608sR, itemParams);
        }
        if (!c1892geA0B.A05().isEmpty()) {
            linearLayout.addView(c2608sR2, itemParams);
        }
        linearLayout.addView(c2608sR3, itemParams);
        A01();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A00(false));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0P() {
        this.A00.removeAllViews();
        AbstractC2495qc.A0K(this);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0Q(C1892ge c1892ge, EnumC1890gc enumC1890gc) {
        String strA0E;
        int i2;
        if (enumC1890gc == EnumC1890gc.A04) {
            return;
        }
        boolean z = enumC1890gc == EnumC1890gc.A05;
        C2590s9 c2590s9 = new C2590s9(this.A02, this.A0D);
        if (z) {
            strA0E = this.A01.A0F();
        } else {
            strA0E = this.A01.A0E();
        }
        C2590s9 c2590s9A0D = c2590s9.A0H(strA0E).A0G(this.A01.A0D()).A0E(c1892ge.A04()).A0D(z ? EnumC2506qn.REPORT_AD : EnumC2506qn.HIDE_AD);
        if (z) {
            i2 = -552389;
        } else {
            i2 = -13272859;
        }
        C2591sA adHiddenView = c2590s9A0D.A0C(i2).A0F(this.A0C != null ? this.A0C.A01() : "").A0L();
        AbstractC2495qc.A0O(adHiddenView, -1);
        AbstractC2495qc.A0X(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A00(true));
        super.A0Q(c1892ge, enumC1890gc);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0R(C1892ge c1892ge, EnumC1890gc enumC1890gc) {
        String strA0H;
        boolean z = enumC1890gc == EnumC1890gc.A05;
        C1027Hi c1027Hi = this.A02;
        InterfaceC2595sE interfaceC2595sE = this.A0D;
        if (z) {
            strA0H = this.A01.A0L();
        } else {
            strA0H = this.A01.A0H();
        }
        C2611sU c2611sU = new C2611sU(c1027Hi, c1892ge, interfaceC2595sE, strA0H, z ? EnumC2506qn.REPORT_AD : EnumC2506qn.HIDE_AD);
        c2611sU.setClickable(true);
        AbstractC2495qc.A0O(c2611sU, -1);
        c2611sU.setPadding(A03 * 2, A03, A03 * 2, A03);
        A01();
        this.A00.removeAllViews();
        this.A00.addView(c2611sU, A00(false));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final boolean A0S() {
        return false;
    }

    public final /* synthetic */ void A0T(View view) {
        this.A0D.A5d();
    }
}
