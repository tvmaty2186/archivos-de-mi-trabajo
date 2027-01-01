package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.zbb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public zbb a;
    public int b;

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i2) {
        y(coordinatorLayout, view, i2);
        if (this.a == null) {
            this.a = new zbb(view);
        }
        zbb zbbVar = this.a;
        View view2 = zbbVar.a;
        zbbVar.b = view2.getTop();
        zbbVar.c = view2.getLeft();
        this.a.a();
        int i3 = this.b;
        if (i3 == 0) {
            return true;
        }
        this.a.b(i3);
        this.b = 0;
        return true;
    }

    public int w() {
        zbb zbbVar = this.a;
        if (zbbVar != null) {
            return zbbVar.d;
        }
        return 0;
    }

    public int x() {
        return w();
    }

    public void y(CoordinatorLayout coordinatorLayout, View view, int i2) {
        coordinatorLayout.v(i2, view);
    }

    public boolean z(int i2) {
        zbb zbbVar = this.a;
        if (zbbVar != null) {
            return zbbVar.b(i2);
        }
        this.b = i2;
        return false;
    }

    public ViewOffsetBehavior() {
        this.b = 0;
    }
}
