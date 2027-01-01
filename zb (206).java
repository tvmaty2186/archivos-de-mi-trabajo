package com.bytedance.adsdk.ugeno.yoga.zb;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.yoga.ea;
import com.bytedance.adsdk.ugeno.yoga.jc;
import com.bytedance.adsdk.ugeno.yoga.ul;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends ViewGroup {
    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof zb) {
            throw null;
        }
        jc jcVarYcx = ea.ycx();
        sya.ycx(new sya.ycx(layoutParams), jcVarYcx, view);
        jcVarYcx.ycx(view);
        jcVarYcx.ycx((ul) new sya.zb());
        throw null;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof sya.ycx;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new sya.ycx(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new sya.ycx(layoutParams);
    }

    public jc getYogaNode() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }
}
