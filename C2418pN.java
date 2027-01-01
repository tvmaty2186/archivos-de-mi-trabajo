package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2418pN {
    public final int[] A00(View view, int i2, int i3) {
        C2030ix c2030ix = (C2030ix) view.getLayoutParams();
        int childHeightSpec = ViewGroup.getChildMeasureSpec(i2, view.getPaddingLeft() + view.getPaddingRight(), c2030ix.width);
        int childWidthSpec = view.getPaddingTop();
        view.measure(childHeightSpec, ViewGroup.getChildMeasureSpec(i3, childWidthSpec + view.getPaddingBottom(), c2030ix.height));
        int childWidthSpec2 = view.getMeasuredWidth();
        int childWidthSpec3 = view.getMeasuredHeight();
        return new int[]{childWidthSpec2 + c2030ix.leftMargin + c2030ix.rightMargin, childWidthSpec3 + c2030ix.bottomMargin + c2030ix.topMargin};
    }
}
