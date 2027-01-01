package com.newleaf.app.android.victor.manager;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ScaleLayoutManager extends ViewPagerLayoutManager {
    public float u;
    public float v;
    public float w;
    public float x;
    public boolean y;

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final float G() {
        float f = this.v;
        if (f == 0.0f) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final boolean K() {
        return this.y;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final float P() {
        return this.b;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final void Q(View view, float f) {
        float f2 = this.e;
        float fAbs = Math.abs((f + f2) - f2);
        float f3 = this.b;
        if (fAbs - f3 > 0.0f) {
            fAbs = f3;
        }
        float f4 = 1.0f - ((1.0f - this.u) * (fAbs / f3));
        view.setScaleX(f4);
        view.setScaleY(f4);
        float fAbs2 = Math.abs(f);
        float f5 = this.x;
        float f6 = this.w;
        float f7 = this.n;
        float f8 = (((f5 - f6) / f7) * fAbs2) + f6;
        if (fAbs2 < f7) {
            f5 = f8;
        }
        view.setAlpha(f5);
    }

    public final void R(float f) {
        assertNotInLayoutOrScroll(null);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.x == f) {
            return;
        }
        this.x = f;
        requestLayout();
    }

    public final void S() {
        assertNotInLayoutOrScroll(null);
        if (this.u == 1.0f) {
            return;
        }
        this.u = 1.0f;
        removeAllViews();
    }
}
