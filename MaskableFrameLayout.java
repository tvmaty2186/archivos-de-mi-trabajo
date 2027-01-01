package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ai9;
import defpackage.bh9;
import defpackage.bi9;
import defpackage.di9;
import defpackage.ho;
import defpackage.my5;
import defpackage.oe7;
import defpackage.w34;
import defpackage.zh9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MaskableFrameLayout extends FrameLayout implements zh9 {
    public static final /* synthetic */ int f = 0;
    public float a;
    public final RectF b;
    public bh9 c;
    public final ai9 d;
    public Boolean e;

    public MaskableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = -1.0f;
        this.b = new RectF();
        this.d = Build.VERSION.SDK_INT >= 33 ? new di9(this) : new bi9(this);
        this.e = null;
        setShapeAppearanceModel(bh9.d(context, attributeSet, i2, 0).b());
    }

    public final void a() {
        if (this.a != -1.0f) {
            float fB = ho.b(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.a);
            setMaskRectF(new RectF(fB, 0.0f, getWidth() - fB, getHeight()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ai9 ai9Var = this.d;
        Path path = ai9Var.e;
        if (!ai9Var.b() || path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        RectF rectF = this.b;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    @NonNull
    public RectF getMaskRectF() {
        return this.b;
    }

    @Deprecated
    public float getMaskXPercentage() {
        return this.a;
    }

    @NonNull
    public bh9 getShapeAppearanceModel() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.e;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            ai9 ai9Var = this.d;
            if (zBooleanValue != ai9Var.a) {
                ai9Var.a = zBooleanValue;
                ai9Var.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ai9 ai9Var = this.d;
        this.e = Boolean.valueOf(ai9Var.a);
        if (true != ai9Var.a) {
            ai9Var.a = true;
            ai9Var.a(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.a != -1.0f) {
            a();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF = this.b;
        if (rectF.isEmpty() || motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setForceCompatClipping(boolean z) {
        ai9 ai9Var = this.d;
        if (z != ai9Var.a) {
            ai9Var.a = z;
            ai9Var.a(this);
        }
    }

    public void setMaskRectF(@NonNull RectF rectF) {
        RectF rectF2 = this.b;
        rectF2.set(rectF);
        ai9 ai9Var = this.d;
        ai9Var.d = rectF2;
        ai9Var.c();
        ai9Var.a(this);
    }

    @Deprecated
    public void setMaskXPercentage(float f2) {
        float fN = w34.n(f2, 0.0f, 1.0f);
        if (this.a != fN) {
            this.a = fN;
            a();
        }
    }

    @Override // defpackage.zh9
    public void setShapeAppearanceModel(@NonNull bh9 bh9Var) {
        bh9 bh9VarH = bh9Var.h(new my5(22));
        this.c = bh9VarH;
        ai9 ai9Var = this.d;
        ai9Var.c = bh9VarH;
        ai9Var.c();
        ai9Var.a(this);
    }

    public void setOnMaskChangedListener(@Nullable oe7 oe7Var) {
    }

    public MaskableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
