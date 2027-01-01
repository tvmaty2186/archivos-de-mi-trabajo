package com.facebook.react.views.drawer;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.drawerlayout.widget.DrawerLayout;
import defpackage.e94;
import defpackage.l2c;
import defpackage.xi3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/views/drawer/ReactDrawerLayout;", "Landroidx/drawerlayout/widget/DrawerLayout;", "", "newDrawerPosition", "", "setDrawerPosition$ReactAndroid_release", "(I)V", "setDrawerPosition", "drawerWidthInPx", "setDrawerWidth$ReactAndroid_release", "setDrawerWidth", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactDrawerLayout extends DrawerLayout {
    public int F;
    public int G;
    public boolean H;

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        try {
            if (!super.onInterceptTouchEvent(motionEvent)) {
                return false;
            }
            e94.E(this, motionEvent);
            this.H = true;
            return true;
        } catch (IllegalArgumentException e) {
            xi3.m(e, "ReactNative", "Error intercepting touch event.");
            return false;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 1 && this.H) {
            e94.D(this, motionEvent);
            this.H = false;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void s() {
        int i2 = this.F;
        View viewE = e(i2);
        if (viewE != null) {
            c(viewE, true);
        } else {
            l2c.h(DrawerLayout.i(i2), "No drawer view found with gravity ");
        }
    }

    public final void setDrawerPosition$ReactAndroid_release(int newDrawerPosition) {
        this.F = newDrawerPosition;
        u();
    }

    public final void setDrawerWidth$ReactAndroid_release(int drawerWidthInPx) {
        this.G = drawerWidthInPx;
        u();
    }

    public final void t() {
        int i2 = this.F;
        View viewE = e(i2);
        if (viewE != null) {
            m(viewE);
        } else {
            l2c.h(DrawerLayout.i(i2), "No drawer view found with gravity ");
        }
    }

    public final void u() {
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.getClass();
            DrawerLayout.LayoutParams layoutParams2 = (DrawerLayout.LayoutParams) layoutParams;
            layoutParams2.a = this.F;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.G;
            childAt.setLayoutParams(layoutParams2);
            childAt.setClickable(true);
        }
    }
}
