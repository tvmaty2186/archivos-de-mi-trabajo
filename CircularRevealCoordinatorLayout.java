package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.oc2;
import defpackage.s71;
import defpackage.t71;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements t71 {
    public final oc2 x;

    public CircularRevealCoordinatorLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = new oc2(this);
    }

    @Override // defpackage.t71
    public final void c() {
        this.x.getClass();
    }

    @Override // defpackage.t71
    public final void d(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        oc2 oc2Var = this.x;
        if (oc2Var != null) {
            oc2Var.e(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // defpackage.t71
    public final boolean f() {
        return super.isOpaque();
    }

    @Override // defpackage.t71
    public final void g() {
        this.x.getClass();
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.x.f;
    }

    @Override // defpackage.t71
    public int getCircularRevealScrimColor() {
        return ((Paint) this.x.d).getColor();
    }

    @Override // defpackage.t71
    @Nullable
    public s71 getRevealInfo() {
        return this.x.i();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        oc2 oc2Var = this.x;
        return oc2Var != null ? oc2Var.j() : super.isOpaque();
    }

    @Override // defpackage.t71
    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.x.l(drawable);
    }

    @Override // defpackage.t71
    public void setCircularRevealScrimColor(int i2) {
        this.x.m(i2);
    }

    @Override // defpackage.t71
    public void setRevealInfo(@Nullable s71 s71Var) {
        this.x.q(s71Var);
    }
}
