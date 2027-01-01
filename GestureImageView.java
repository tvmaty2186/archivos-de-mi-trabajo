package com.alexvasilkov.gestures.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import defpackage.adb;
import defpackage.ca1;
import defpackage.fa1;
import defpackage.og9;
import defpackage.p74;
import defpackage.q74;
import defpackage.qo;
import defpackage.r74;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class GestureImageView extends ImageView implements r74, fa1, qo {
    public p74 a;
    public final ca1 b;
    public final ca1 c;
    public final Matrix d;
    public adb e;

    public GestureImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = new ca1(this);
        this.c = new ca1(this);
        this.d = new Matrix();
        if (this.a == null) {
            this.a = new p74(this);
        }
        this.a.C.a(context, attributeSet);
        p74 p74Var = this.a;
        p74Var.d.add(new q74(this, 1));
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.c.a(canvas);
        this.b.a(canvas);
        super.draw(canvas);
    }

    @Override // defpackage.qo
    public adb getPositionAnimator() {
        if (this.e == null) {
            this.e = new adb(this);
        }
        return this.e;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        og9 og9Var = this.a.C;
        int paddingLeft = (i2 - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (i3 - getPaddingTop()) - getPaddingBottom();
        og9Var.a = paddingLeft;
        og9Var.b = paddingTop;
        this.a.h();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.onTouch(this, motionEvent);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (this.a == null) {
            this.a = new p74(this);
        }
        og9 og9Var = this.a.C;
        float f = og9Var.f;
        float f2 = og9Var.g;
        if (drawable == null) {
            og9Var.f = 0;
            og9Var.g = 0;
        } else if (drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            boolean z = og9Var.e;
            int i2 = z ? og9Var.c : og9Var.a;
            int i3 = z ? og9Var.d : og9Var.b;
            og9Var.f = i2;
            og9Var.g = i3;
        } else {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            og9Var.f = intrinsicWidth;
            og9Var.g = intrinsicHeight;
        }
        float f3 = og9Var.f;
        float f4 = og9Var.g;
        if (f3 <= 0.0f || f4 <= 0.0f || f <= 0.0f || f2 <= 0.0f) {
            this.a.h();
            return;
        }
        float fMin = Math.min(f / f3, f2 / f4);
        p74 p74Var = this.a;
        p74Var.F.e = fMin;
        p74Var.j();
        this.a.F.e = 0.0f;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        setImageDrawable(getContext().getDrawable(i2));
    }

    @Override // defpackage.r74
    public p74 getController() {
        return this.a;
    }

    public GestureImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
