package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.bh9;
import defpackage.d7b;
import defpackage.f94;
import defpackage.g96;
import defpackage.gk3;
import defpackage.jh0;
import defpackage.jr0;
import defpackage.kh0;
import defpackage.lb0;
import defpackage.lh0;
import defpackage.mh0;
import defpackage.n03;
import defpackage.p6b;
import defpackage.pe8;
import defpackage.r6b;
import defpackage.so9;
import defpackage.ve9;
import defpackage.yk7;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class BaseTransientBottomBar$SnackbarBaseLayout extends FrameLayout {
    public static final lh0 l = new lh0(0);
    public mh0 a;
    public final bh9 b;
    public int c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f1063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f1064i;
    public Rect j;
    public boolean k;

    public BaseTransientBottomBar$SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(yk7.k0(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, pe8.b0);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = d7b.a;
            r6b.s(this, dimensionPixelSize);
        }
        this.c = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.b = bh9.d(context2, attributeSet, 0, 0).b();
        }
        this.d = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(jr0.n(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(f94.D(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.e = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(l);
        setFocusable(true);
        if (getBackground() == null) {
            int iK = lb0.K(getBackgroundOverlayColorAlpha(), lb0.y(R.attr.colorSurface, this), lb0.y(R.attr.colorOnSurface, this));
            bh9 bh9Var = this.b;
            if (bh9Var != null) {
                gk3 gk3Var = mh0.w;
                g96 g96Var = new g96(bh9Var);
                g96Var.n(ColorStateList.valueOf(iK));
                drawable = g96Var;
            } else {
                Resources resources = getResources();
                gk3 gk3Var2 = mh0.w;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iK);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.f1063h;
            if (colorStateList != null) {
                n03.h(drawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = d7b.a;
            setBackground(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseTransientBottomBar(mh0 mh0Var) {
        this.a = mh0Var;
    }

    public float getActionTextColorAlpha() {
        return this.e;
    }

    public int getAnimationMode() {
        return this.c;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.d;
    }

    public int getMaxInlineActionWidth() {
        return this.g;
    }

    public int getMaxWidth() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mh0 mh0Var = this.a;
        if (mh0Var != null) {
            mh0Var.b();
        }
        WeakHashMap weakHashMap = d7b.a;
        p6b.c(this);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i2;
        boolean z;
        super.onDetachedFromWindow();
        mh0 mh0Var = this.a;
        if (mh0Var != null) {
            ve9 ve9VarH = ve9.H();
            kh0 kh0Var = mh0Var.v;
            synchronized (ve9VarH.b) {
                i2 = 1;
                if (!ve9VarH.N(kh0Var)) {
                    so9 so9Var = (so9) ve9VarH.e;
                    z = so9Var != null && so9Var.a.get() == kh0Var;
                }
            }
            if (z) {
                mh0.z.post(new jh0(mh0Var, i2));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        mh0 mh0Var = this.a;
        if (mh0Var == null || !mh0Var.s) {
            return;
        }
        mh0Var.e();
        mh0Var.s = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int i4 = this.f;
        if (i4 <= 0 || getMeasuredWidth() <= i4) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), i3);
    }

    public void setAnimationMode(int i2) {
        this.c = i2;
    }

    @Override // android.view.View
    public void setBackground(@Nullable Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        if (drawable != null && this.f1063h != null) {
            drawable = drawable.mutate();
            n03.h(drawable, this.f1063h);
            n03.i(drawable, this.f1064i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        this.f1063h = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            n03.h(drawableMutate, colorStateList);
            n03.i(drawableMutate, this.f1064i);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1064i = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            n03.i(drawableMutate, mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (this.k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        mh0 mh0Var = this.a;
        if (mh0Var != null) {
            gk3 gk3Var = mh0.w;
            mh0Var.f();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : l);
        super.setOnClickListener(onClickListener);
    }
}
