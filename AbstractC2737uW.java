package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2737uW {
    public static final int A00 = AbstractC2495qc.A00();

    public static void A00(C1027Hi c1027Hi, ViewGroup viewGroup, String str) {
        new AsyncTaskC0961Et(viewGroup, c1027Hi).A07(str);
        View view = new View(c1027Hi);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        AbstractC2495qc.A0V(view, c1027Hi);
        viewGroup.addView(view, 0);
    }

    public static void A01(C1027Hi c1027Hi, ViewGroup viewGroup, String str, int i2) {
        new AsyncTaskC0961Et(viewGroup, c1027Hi).A07(str);
        View view = new View(c1027Hi);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        view.setBackgroundColor(i2);
        viewGroup.addView(view, 0);
    }
}
