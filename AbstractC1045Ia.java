package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1045Ia extends AbstractC2025is {
    public static String[] A01 = {"ufm8s7LRmOM7", "sIBwdoM05ajejE", "0NxvrnR7UZDHrBy4xVhLU5lsqzWJ5R3x", "FsILnIqpIa8iE3wffvJrO4tNlZdDmpUd", "wKnqjXSh8f61FKWyknAGi8xlXXoDdiLA", "lpMPMGmveEx5YZPPZgDkriuB4nzdouJK", "fQPzW90JHWOApVaaQbndX59CGXgCnXlm", "Pp9SKBa6RS3IfLIGXA9e4oeVKGHa5CsE"};
    public boolean A00 = true;

    public abstract boolean A0X(AbstractC2047jE abstractC2047jE);

    public abstract boolean A0Y(AbstractC2047jE abstractC2047jE);

    public abstract boolean A0Z(AbstractC2047jE abstractC2047jE, int i2, int i3, int i4, int i5);

    public abstract boolean A0a(AbstractC2047jE abstractC2047jE, AbstractC2047jE abstractC2047jE2, int i2, int i3, int i4, int i5);

    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final boolean A0N(AbstractC2047jE abstractC2047jE) {
        return !this.A00 || abstractC2047jE.A0m();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final boolean A0O(AbstractC2047jE abstractC2047jE, C2024ir c2024ir, C2024ir c2024ir2) {
        if (c2024ir != null && (c2024ir.A01 != c2024ir2.A01 || c2024ir.A03 != c2024ir2.A03)) {
            return A0Z(abstractC2047jE, c2024ir.A01, c2024ir.A03, c2024ir2.A01, c2024ir2.A03);
        }
        return A0X(abstractC2047jE);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final boolean A0P(AbstractC2047jE abstractC2047jE, C2024ir c2024ir, C2024ir c2024ir2) {
        int i2 = c2024ir.A01;
        int i3 = c2024ir.A03;
        View view = abstractC2047jE.A0H;
        int oldLeft = c2024ir2 == null ? view.getLeft() : c2024ir2.A01;
        int oldTop = c2024ir2 == null ? view.getTop() : c2024ir2.A03;
        if (!abstractC2047jE.A0n() && (i2 != oldLeft || i3 != oldTop)) {
            view.layout(oldLeft, oldTop, view.getWidth() + oldLeft, view.getHeight() + oldTop);
            return A0Z(abstractC2047jE, i2, i3, oldLeft, oldTop);
        }
        return A0Y(abstractC2047jE);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final boolean A0Q(AbstractC2047jE abstractC2047jE, C2024ir c2024ir, C2024ir c2024ir2) {
        if (c2024ir.A01 != c2024ir2.A01 || c2024ir.A03 != c2024ir2.A03) {
            return A0Z(abstractC2047jE, c2024ir.A01, c2024ir.A03, c2024ir2.A01, c2024ir2.A03);
        }
        A0U(abstractC2047jE);
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final boolean A0R(AbstractC2047jE abstractC2047jE, AbstractC2047jE abstractC2047jE2, C2024ir c2024ir, C2024ir c2024ir2) {
        int fromTop;
        int toLeft;
        int i2 = c2024ir.A01;
        int fromLeft = c2024ir.A03;
        if (abstractC2047jE2.A0s()) {
            fromTop = c2024ir.A01;
            toLeft = c2024ir.A03;
        } else {
            fromTop = c2024ir2.A01;
            toLeft = c2024ir2.A03;
        }
        int toTop = A01[1].length();
        if (toTop != 14) {
            throw new RuntimeException();
        }
        A01[1] = "7F8ns227Orjao7";
        return A0a(abstractC2047jE, abstractC2047jE2, i2, fromLeft, fromTop, toLeft);
    }

    public final void A0T(AbstractC2047jE abstractC2047jE) {
        A0K(abstractC2047jE);
    }

    public final void A0U(AbstractC2047jE abstractC2047jE) {
        A0K(abstractC2047jE);
    }

    public final void A0V(AbstractC2047jE abstractC2047jE) {
        A0K(abstractC2047jE);
    }

    public final void A0W(AbstractC2047jE abstractC2047jE, boolean z) {
        A0K(abstractC2047jE);
    }
}
