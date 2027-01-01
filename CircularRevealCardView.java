package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import defpackage.oc2;
import defpackage.s71;
import defpackage.t71;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class CircularRevealCardView extends MaterialCardView implements t71 {
    public final oc2 n;

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = new oc2(this);
    }

    @Override // defpackage.t71
    public final void c() {
        this.n.getClass();
    }

    @Override // defpackage.t71
    public final void d(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        oc2 oc2Var = this.n;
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
        this.n.getClass();
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.n.f;
    }

    @Override // defpackage.t71
    public int getCircularRevealScrimColor() {
        return ((Paint) this.n.d).getColor();
    }

    @Override // defpackage.t71
    @Nullable
    public s71 getRevealInfo() {
        return this.n.i();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        oc2 oc2Var = this.n;
        return oc2Var != null ? oc2Var.j() : super.isOpaque();
    }

    @Override // defpackage.t71
    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.n.l(drawable);
    }

    @Override // defpackage.t71
    public void setCircularRevealScrimColor(int i2) {
        this.n.m(i2);
    }

    @Override // defpackage.t71
    public void setRevealInfo(@Nullable s71 s71Var) {
        this.n.q(s71Var);
    }
}
