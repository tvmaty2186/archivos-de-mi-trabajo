package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.oc2;
import defpackage.s71;
import defpackage.t71;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class CircularRevealFrameLayout extends FrameLayout implements t71 {
    public final oc2 a;

    public CircularRevealFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new oc2(this);
    }

    @Override // defpackage.t71
    public final void c() {
        this.a.getClass();
    }

    @Override // defpackage.t71
    public final void d(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        oc2 oc2Var = this.a;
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
        this.a.getClass();
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.a.f;
    }

    @Override // defpackage.t71
    public int getCircularRevealScrimColor() {
        return ((Paint) this.a.d).getColor();
    }

    @Override // defpackage.t71
    @Nullable
    public s71 getRevealInfo() {
        return this.a.i();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        oc2 oc2Var = this.a;
        return oc2Var != null ? oc2Var.j() : super.isOpaque();
    }

    @Override // defpackage.t71
    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.a.l(drawable);
    }

    @Override // defpackage.t71
    public void setCircularRevealScrimColor(int i2) {
        this.a.m(i2);
    }

    @Override // defpackage.t71
    public void setRevealInfo(@Nullable s71 s71Var) {
        this.a.q(s71Var);
    }
}
