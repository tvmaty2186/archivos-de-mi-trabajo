package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2010ib {
    public int A00;
    public int A01;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public boolean A09;
    public boolean A0B = true;
    public int A02 = 0;
    public boolean A0A = false;
    public List<AbstractC2047jE> A08 = null;

    private View A00() {
        int size = this.A08.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.A08.get(i2).A0H;
            C2030ix c2030ix = (C2030ix) view.getLayoutParams();
            if (!c2030ix.A02()) {
                int i3 = this.A01;
                int size2 = c2030ix.A00();
                if (i3 == size2) {
                    A02(view);
                    return view;
                }
            }
        }
        return null;
    }

    private final View A01(View view) {
        int size = this.A08.size();
        View view2 = null;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            View view3 = this.A08.get(i3).A0H;
            C2030ix c2030ix = (C2030ix) view3.getLayoutParams();
            if (view3 != view && !c2030ix.A02()) {
                int iA00 = c2030ix.A00();
                int size2 = this.A01;
                int i4 = iA00 - size2;
                int size3 = this.A03;
                int i5 = i4 * size3;
                if (i5 >= 0 && i5 < i2) {
                    view2 = view3;
                    i2 = i5;
                    if (i5 == 0) {
                        break;
                    }
                }
            }
        }
        return view2;
    }

    private final void A02(View view) {
        View closest = A01(view);
        if (closest == null) {
            this.A01 = -1;
        } else {
            this.A01 = ((C2030ix) closest.getLayoutParams()).A00();
        }
    }

    public final View A03(C2037j4 c2037j4) {
        if (this.A08 != null) {
            return A00();
        }
        View viewA0H = c2037j4.A0H(this.A01);
        this.A01 += this.A03;
        return viewA0H;
    }

    public final void A04() {
        A02(null);
    }

    public final boolean A05(C2044jB c2044jB) {
        return this.A01 >= 0 && this.A01 < c2044jB.A03();
    }
}
