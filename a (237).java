package androidx.slidingpanelayout.widget;

import android.view.View;
import android.view.ViewGroup;
import defpackage.hya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends hya {
    public final /* synthetic */ SlidingPaneLayout j;

    public a(SlidingPaneLayout slidingPaneLayout) {
        this.j = slidingPaneLayout;
    }

    @Override // defpackage.hya
    public final int K(View view) {
        return this.j.j;
    }

    @Override // defpackage.hya
    public final void Y(int i2, int i3) {
        SlidingPaneLayout slidingPaneLayout = this.j;
        slidingPaneLayout.o.c(i3, slidingPaneLayout.g);
    }

    @Override // defpackage.hya
    public final void a0(int i2, View view) {
        SlidingPaneLayout slidingPaneLayout = this.j;
        int childCount = slidingPaneLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = slidingPaneLayout.getChildAt(i3);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Override // defpackage.hya
    public final void b0(int i2) {
        SlidingPaneLayout slidingPaneLayout = this.j;
        if (slidingPaneLayout.o.a == 0) {
            float f = slidingPaneLayout.f268h;
            View view = slidingPaneLayout.g;
            if (f != 0.0f) {
                slidingPaneLayout.sendAccessibilityEvent(32);
                slidingPaneLayout.p = true;
            } else {
                slidingPaneLayout.f(view);
                slidingPaneLayout.sendAccessibilityEvent(32);
                slidingPaneLayout.p = false;
            }
        }
    }

    @Override // defpackage.hya
    public final void c0(View view, int i2, int i3) {
        SlidingPaneLayout slidingPaneLayout = this.j;
        if (slidingPaneLayout.g == null) {
            slidingPaneLayout.f268h = 0.0f;
        } else {
            boolean zC = slidingPaneLayout.c();
            SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) slidingPaneLayout.g.getLayoutParams();
            int width = slidingPaneLayout.g.getWidth();
            if (zC) {
                i2 = (slidingPaneLayout.getWidth() - i2) - width;
            }
            float paddingRight = (i2 - ((zC ? slidingPaneLayout.getPaddingRight() : slidingPaneLayout.getPaddingLeft()) + (zC ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / slidingPaneLayout.j;
            slidingPaneLayout.f268h = paddingRight;
            if (slidingPaneLayout.l != 0) {
                slidingPaneLayout.d(paddingRight);
            }
            if (layoutParams.c) {
                slidingPaneLayout.a(slidingPaneLayout.g, slidingPaneLayout.f268h, slidingPaneLayout.a);
            }
        }
        slidingPaneLayout.invalidate();
    }

    @Override // defpackage.hya
    public final void d0(View view, float f, float f2) {
        int paddingLeft;
        SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) view.getLayoutParams();
        SlidingPaneLayout slidingPaneLayout = this.j;
        if (slidingPaneLayout.c()) {
            int paddingRight = slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            if (f < 0.0f || (f == 0.0f && slidingPaneLayout.f268h > 0.5f)) {
                paddingRight += slidingPaneLayout.j;
            }
            paddingLeft = (slidingPaneLayout.getWidth() - paddingRight) - slidingPaneLayout.g.getWidth();
        } else {
            paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + slidingPaneLayout.getPaddingLeft();
            if (f > 0.0f || (f == 0.0f && slidingPaneLayout.f268h > 0.5f)) {
                paddingLeft += slidingPaneLayout.j;
            }
        }
        slidingPaneLayout.o.s(paddingLeft, view.getTop());
        slidingPaneLayout.invalidate();
    }

    @Override // defpackage.hya
    public final int s(int i2, View view) {
        SlidingPaneLayout slidingPaneLayout = this.j;
        SlidingPaneLayout.LayoutParams layoutParams = (SlidingPaneLayout.LayoutParams) slidingPaneLayout.g.getLayoutParams();
        if (!slidingPaneLayout.c()) {
            int paddingLeft = slidingPaneLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i2, paddingLeft), slidingPaneLayout.j + paddingLeft);
        }
        int width = slidingPaneLayout.getWidth() - (slidingPaneLayout.g.getWidth() + (slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
        return Math.max(Math.min(i2, width), width - slidingPaneLayout.j);
    }

    @Override // defpackage.hya
    public final int t(int i2, View view) {
        return view.getTop();
    }

    @Override // defpackage.hya
    public final boolean u0(int i2, View view) {
        if (this.j.k) {
            return false;
        }
        return ((SlidingPaneLayout.LayoutParams) view.getLayoutParams()).b;
    }
}
