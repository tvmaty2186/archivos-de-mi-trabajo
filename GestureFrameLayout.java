package com.alexvasilkov.gestures.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import defpackage.adb;
import defpackage.og9;
import defpackage.p74;
import defpackage.q74;
import defpackage.qo;
import defpackage.r74;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class GestureFrameLayout extends FrameLayout implements r74, qo {
    public final p74 a;
    public adb b;
    public final Matrix c;
    public final Matrix d;
    public final RectF e;
    public final float[] f;
    public MotionEvent g;

    public GestureFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = new Matrix();
        this.d = new Matrix();
        this.e = new RectF();
        this.f = new float[2];
        p74 p74Var = new p74(this);
        this.a = p74Var;
        p74Var.C.a(context, attributeSet);
        p74Var.d.add(new q74(this, 0));
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 0) {
            super.addView(view, i2, layoutParams);
        } else {
            zg0.p("GestureFrameLayout can contain only one child");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.g = motionEvent;
        float x = motionEvent.getX();
        float[] fArr = this.f;
        fArr[0] = x;
        fArr[1] = motionEvent.getY();
        this.d.mapPoints(fArr);
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setLocation(fArr[0], fArr[1]);
        try {
            return super.dispatchTouchEvent(motionEventObtain);
        } finally {
            motionEventObtain.recycle();
        }
    }

    @Override // defpackage.qo
    public adb getPositionAnimator() {
        if (this.b == null) {
            this.b = new adb(this);
        }
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        float f = rect.left;
        float f2 = rect.top;
        float f3 = rect.right;
        float f4 = rect.bottom;
        RectF rectF = this.e;
        rectF.set(f, f2, f3, f4);
        this.c.mapRect(rectF);
        rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int paddingRight = getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5;
        int i6 = marginLayoutParams.width;
        int iMakeMeasureSpec = i6 == -2 ? View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0) : ViewGroup.getChildMeasureSpec(i2, paddingRight, i6);
        int i7 = marginLayoutParams.height;
        view.measure(iMakeMeasureSpec, i7 == -2 ? View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i4), 0) : ViewGroup.getChildMeasureSpec(i4, paddingBottom, i7));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.g;
        p74 p74Var = this.a;
        p74Var.f3782i = true;
        return p74Var.g(this, motionEvent2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        View childAt = getChildCount() == 0 ? null : getChildAt(0);
        if (childAt != null) {
            p74 p74Var = this.a;
            og9 og9Var = p74Var.C;
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            og9Var.f = measuredWidth;
            og9Var.g = measuredHeight;
            p74Var.j();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        p74 p74Var = this.a;
        og9 og9Var = p74Var.C;
        int paddingLeft = (i2 - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (i3 - getPaddingTop()) - getPaddingBottom();
        og9Var.a = paddingLeft;
        og9Var.b = paddingTop;
        p74Var.j();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.onTouch(this, this.g);
    }

    @Override // defpackage.r74
    public p74 getController() {
        return this.a;
    }

    public GestureFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
