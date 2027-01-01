package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.a;
import androidx.coordinatorlayout.widget.c;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.stateful.ExtendableSavedState;
import com.newleaf.app.android.victor.R;
import defpackage.ab6;
import defpackage.b72;
import defpackage.bh9;
import defpackage.cr3;
import defpackage.d7b;
import defpackage.dr3;
import defpackage.er3;
import defpackage.f94;
import defpackage.gu;
import defpackage.hf2;
import defpackage.hl9;
import defpackage.jna;
import defpackage.jr0;
import defpackage.ju;
import defpackage.lb0;
import defpackage.lu0;
import defpackage.n03;
import defpackage.nq0;
import defpackage.oz6;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.rg3;
import defpackage.rq9;
import defpackage.uq0;
import defpackage.vq0;
import defpackage.vq3;
import defpackage.w34;
import defpackage.wn6;
import defpackage.wq0;
import defpackage.wq3;
import defpackage.yi3;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zh9;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements rg3, zh9, a {
    public ColorStateList b;
    public PorterDuff.Mode c;
    public ColorStateList d;
    public PorterDuff.Mode e;
    public ColorStateList f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1035i;
    public int j;
    public boolean k;
    public final Rect l;
    public final Rect m;
    public final ju n;
    public final rq9 o;
    public er3 p;

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        Drawable drawable;
        Drawable layerDrawable;
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_Design_FloatingActionButton), attributeSet, i2);
        this.l = new Rect();
        this.m = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.s, i2, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.b = jr0.n(context2, typedArrayL, 1);
        this.c = f94.D(typedArrayL.getInt(2, -1), null);
        this.f = jr0.n(context2, typedArrayL, 12);
        this.g = typedArrayL.getInt(7, -1);
        this.f1034h = typedArrayL.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayL.getDimensionPixelSize(3, 0);
        float dimension = typedArrayL.getDimension(4, 0.0f);
        float dimension2 = typedArrayL.getDimension(9, 0.0f);
        float dimension3 = typedArrayL.getDimension(11, 0.0f);
        this.k = typedArrayL.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayL.getDimensionPixelSize(10, 0));
        wn6 wn6VarA = wn6.a(context2, typedArrayL, 15);
        wn6 wn6VarA2 = wn6.a(context2, typedArrayL, 8);
        bh9 bh9VarB = bh9.c(context2, attributeSet, i2, R.style.Widget_Design_FloatingActionButton, bh9.m).b();
        boolean z = typedArrayL.getBoolean(5, false);
        setEnabled(typedArrayL.getBoolean(0, true));
        typedArrayL.recycle();
        ju juVar = new ju(this);
        this.n = juVar;
        juVar.b(attributeSet, i2);
        rq9 rq9Var = new rq9();
        rq9Var.a = false;
        rq9Var.b = 0;
        rq9Var.c = this;
        this.o = rq9Var;
        getImpl().h(bh9VarB);
        cr3 impl = getImpl();
        ColorStateList colorStateList = this.b;
        PorterDuff.Mode mode = this.c;
        ColorStateList colorStateList2 = this.f;
        er3 er3Var = (er3) impl;
        FloatingActionButton floatingActionButton = er3Var.u;
        bh9 bh9Var = er3Var.a;
        bh9Var.getClass();
        dr3 dr3Var = new dr3(bh9Var);
        er3Var.b = dr3Var;
        dr3Var.setTintList(colorStateList);
        if (mode != null) {
            er3Var.b.setTintMode(mode);
        }
        er3Var.b.k(floatingActionButton.getContext());
        if (dimensionPixelSize > 0) {
            Context context3 = floatingActionButton.getContext();
            bh9 bh9Var2 = er3Var.a;
            bh9Var2.getClass();
            nq0 nq0Var = new nq0(bh9Var2);
            int color = pq1.getColor(context3, R.color.design_fab_stroke_top_outer_color);
            int color2 = pq1.getColor(context3, R.color.design_fab_stroke_top_inner_color);
            int color3 = pq1.getColor(context3, R.color.design_fab_stroke_end_inner_color);
            int color4 = pq1.getColor(context3, R.color.design_fab_stroke_end_outer_color);
            nq0Var.f3749i = color;
            nq0Var.j = color2;
            nq0Var.k = color3;
            nq0Var.l = color4;
            float f = dimensionPixelSize;
            if (nq0Var.f3748h != f) {
                nq0Var.f3748h = f;
                nq0Var.b.setStrokeWidth(f * 1.3333f);
                nq0Var.n = true;
                nq0Var.invalidateSelf();
            }
            if (colorStateList != null) {
                nq0Var.m = colorStateList.getColorForState(nq0Var.getState(), nq0Var.m);
            }
            nq0Var.p = colorStateList;
            nq0Var.n = true;
            nq0Var.invalidateSelf();
            er3Var.d = nq0Var;
            nq0 nq0Var2 = er3Var.d;
            nq0Var2.getClass();
            dr3 dr3Var2 = er3Var.b;
            dr3Var2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{nq0Var2, dr3Var2});
            drawable = null;
        } else {
            drawable = null;
            er3Var.d = null;
            layerDrawable = er3Var.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(w34.I(colorStateList2), layerDrawable, drawable);
        er3Var.c = rippleDrawable;
        er3Var.e = rippleDrawable;
        getImpl().k = dimensionPixelSize2;
        cr3 impl2 = getImpl();
        if (impl2.f2564h != dimension) {
            impl2.f2564h = dimension;
            impl2.e(dimension, impl2.f2565i, impl2.j);
        }
        cr3 impl3 = getImpl();
        if (impl3.f2565i != dimension2) {
            impl3.f2565i = dimension2;
            impl3.e(impl3.f2564h, dimension2, impl3.j);
        }
        cr3 impl4 = getImpl();
        if (impl4.j != dimension3) {
            impl4.j = dimension3;
            impl4.e(impl4.f2564h, impl4.f2565i, dimension3);
        }
        getImpl().m = wn6VarA;
        getImpl().n = wn6VarA2;
        getImpl().f = z;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private cr3 getImpl() {
        if (this.p == null) {
            this.p = new er3(this, new ab6(this, 25));
        }
        return this.p;
    }

    public final void c(uq0 uq0Var) {
        cr3 impl = getImpl();
        if (impl.s == null) {
            impl.s = new ArrayList();
        }
        impl.s.add(uq0Var);
    }

    public final void d(uq0 uq0Var) {
        cr3 impl = getImpl();
        if (impl.r == null) {
            impl.r = new ArrayList();
        }
        impl.r.add(uq0Var);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cr3 impl = getImpl();
        getDrawableState();
        impl.getClass();
    }

    public final void e(oz6 oz6Var) {
        cr3 impl = getImpl();
        vq3 vq3Var = new vq3(this, oz6Var);
        if (impl.t == null) {
            impl.t = new ArrayList();
        }
        impl.t.add(vq3Var);
    }

    public final int f(int i2) {
        int i3 = this.f1034h;
        if (i3 != 0) {
            return i3;
        }
        Resources resources = getResources();
        if (i2 != -1) {
            return i2 != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? f(1) : f(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(wq0 wq0Var, boolean z) {
        cr3 impl = getImpl();
        int i2 = 0;
        b72 b72Var = wq0Var == null ? null : new b72(this, 15, wq0Var, 0 == true ? 1 : 0);
        FloatingActionButton floatingActionButton = impl.u;
        FloatingActionButton floatingActionButton2 = impl.u;
        int visibility = floatingActionButton.getVisibility();
        int i3 = impl.q;
        if (visibility == 0) {
            if (i3 == 1) {
                return;
            }
        } else if (i3 != 2) {
            return;
        }
        Animator animator = impl.l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = d7b.a;
        if (!floatingActionButton2.isLaidOut() || floatingActionButton2.isInEditMode()) {
            floatingActionButton2.a(z ? 8 : 4, z);
            if (b72Var != null) {
                ((lb0) b72Var.b).O((FloatingActionButton) b72Var.c);
                return;
            }
            return;
        }
        wn6 wn6Var = impl.n;
        AnimatorSet animatorSetB = wn6Var != null ? impl.b(wn6Var, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, 0.4f, 0.4f, cr3.D, cr3.E);
        animatorSetB.addListener(new wq3(impl, z, b72Var));
        ArrayList arrayList = impl.s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                animatorSetB.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetB.start();
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.b;
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.c;
    }

    @Override // androidx.coordinatorlayout.widget.a
    @NonNull
    public CoordinatorLayout.Behavior<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return ((er3) getImpl()).u.getElevation();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f2565i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().j;
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().e;
    }

    public int getCustomSize() {
        return this.f1034h;
    }

    public int getExpandedComponentIdHint() {
        return this.o.b;
    }

    @Nullable
    public wn6 getHideMotionSpec() {
        return getImpl().n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f;
    }

    @NonNull
    public bh9 getShapeAppearanceModel() {
        bh9 bh9Var = getImpl().a;
        bh9Var.getClass();
        return bh9Var;
    }

    @Nullable
    public wn6 getShowMotionSpec() {
        return getImpl().m;
    }

    public int getSize() {
        return this.g;
    }

    public int getSizeDimension() {
        return f(this.g);
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.d;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.e;
    }

    public boolean getUseCompatPadding() {
        return this.k;
    }

    public final boolean h() {
        cr3 impl = getImpl();
        int visibility = impl.u.getVisibility();
        int i2 = impl.q;
        if (visibility == 0) {
            if (i2 != 1) {
                return false;
            }
        } else if (i2 == 2) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        cr3 impl = getImpl();
        int visibility = impl.u.getVisibility();
        int i2 = impl.q;
        if (visibility != 0) {
            if (i2 != 2) {
                return false;
            }
        } else if (i2 == 1) {
            return false;
        }
        return true;
    }

    public final void j(Rect rect) {
        int i2 = rect.left;
        Rect rect2 = this.l;
        rect.left = i2 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().getClass();
    }

    public final void k() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(gu.c(colorForState, mode));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(vq0 vq0Var, boolean z) {
        cr3 impl = getImpl();
        int i2 = 0;
        b72 b72Var = vq0Var == null ? null : new b72(this, 15, vq0Var, 0 == true ? 1 : 0);
        FloatingActionButton floatingActionButton = impl.u;
        Matrix matrix = impl.z;
        FloatingActionButton floatingActionButton2 = impl.u;
        int visibility = floatingActionButton.getVisibility();
        int i3 = impl.q;
        if (visibility != 0) {
            if (i3 == 2) {
                return;
            }
        } else if (i3 != 1) {
            return;
        }
        Animator animator = impl.l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z2 = impl.m == null;
        WeakHashMap weakHashMap = d7b.a;
        if (!floatingActionButton2.isLaidOut() || floatingActionButton2.isInEditMode()) {
            floatingActionButton.a(0, z);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.o = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
            if (b72Var != null) {
                ((lb0) b72Var.b).P();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z2 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z2 ? 0.4f : 0.0f);
            float f = z2 ? 0.4f : 0.0f;
            impl.o = f;
            impl.a(f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
        }
        wn6 wn6Var = impl.m;
        AnimatorSet animatorSetB = wn6Var != null ? impl.b(wn6Var, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, 1.0f, 1.0f, cr3.B, cr3.C);
        animatorSetB.addListener(new yi3(impl, z, b72Var));
        ArrayList arrayList = impl.r;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                animatorSetB.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cr3 impl = getImpl();
        dr3 dr3Var = impl.b;
        if (dr3Var != null) {
            lu0.w0(impl.u, dr3Var);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().u.getViewTreeObserver();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        int sizeDimension = getSizeDimension();
        this.f1035i = (sizeDimension - this.j) / 2;
        getImpl().i();
        int iMin = Math.min(View.resolveSize(sizeDimension, i2), View.resolveSize(sizeDimension, i3));
        Rect rect = this.l;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.getSuperState());
        Bundle bundle = (Bundle) extendableSavedState.extendableStates.get("expandableWidgetHelper");
        bundle.getClass();
        rq9 rq9Var = this.o;
        rq9Var.getClass();
        rq9Var.a = bundle.getBoolean("expanded", false);
        rq9Var.b = bundle.getInt("expandedComponentIdHint", 0);
        if (rq9Var.a) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) rq9Var.c;
            ViewParent parent = floatingActionButton.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).m(floatingActionButton);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        hl9 hl9Var = extendableSavedState.extendableStates;
        rq9 rq9Var = this.o;
        rq9Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", rq9Var.a);
        bundle.putInt("expandedComponentIdHint", rq9Var.b);
        hl9Var.put("expandableWidgetHelper", bundle);
        return extendableSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.m;
            rect.set(0, 0, measuredWidth, measuredHeight);
            j(rect);
            er3 er3Var = this.p;
            int i2 = -(er3Var.f ? Math.max((er3Var.k - er3Var.u.getSizeDimension()) / 2, 0) : 0);
            rect.inset(i2, i2);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.b != colorStateList) {
            this.b = colorStateList;
            cr3 impl = getImpl();
            dr3 dr3Var = impl.b;
            if (dr3Var != null) {
                dr3Var.setTintList(colorStateList);
            }
            nq0 nq0Var = impl.d;
            if (nq0Var != null) {
                if (colorStateList != null) {
                    nq0Var.m = colorStateList.getColorForState(nq0Var.getState(), nq0Var.m);
                }
                nq0Var.p = colorStateList;
                nq0Var.n = true;
                nq0Var.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.c != mode) {
            this.c = mode;
            dr3 dr3Var = getImpl().b;
            if (dr3Var != null) {
                dr3Var.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f) {
        cr3 impl = getImpl();
        if (impl.f2564h != f) {
            impl.f2564h = f;
            impl.e(f, impl.f2565i, impl.j);
        }
    }

    public void setCompatElevationResource(int i2) {
        setCompatElevation(getResources().getDimension(i2));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        cr3 impl = getImpl();
        if (impl.f2565i != f) {
            impl.f2565i = f;
            impl.e(impl.f2564h, f, impl.j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i2) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i2));
    }

    public void setCompatPressedTranslationZ(float f) {
        cr3 impl = getImpl();
        if (impl.j != f) {
            impl.j = f;
            impl.e(impl.f2564h, impl.f2565i, f);
        }
    }

    public void setCompatPressedTranslationZResource(int i2) {
        setCompatPressedTranslationZ(getResources().getDimension(i2));
    }

    public void setCustomSize(int i2) {
        if (i2 < 0) {
            zg0.p("Custom size must be non-negative");
        } else if (i2 != this.f1034h) {
            this.f1034h = i2;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        dr3 dr3Var = getImpl().b;
        if (dr3Var != null) {
            dr3Var.m(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().f) {
            getImpl().f = z;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i2) {
        this.o.b = i2;
    }

    public void setHideMotionSpec(@Nullable wn6 wn6Var) {
        getImpl().n = wn6Var;
    }

    public void setHideMotionSpecResource(int i2) {
        setHideMotionSpec(wn6.b(i2, getContext()));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            cr3 impl = getImpl();
            float f = impl.o;
            impl.o = f;
            Matrix matrix = impl.z;
            impl.a(f, matrix);
            impl.u.setImageMatrix(matrix);
            if (this.d != null) {
                k();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        this.n.c(i2);
        k();
    }

    public void setMaxImageSize(int i2) {
        this.j = i2;
        cr3 impl = getImpl();
        if (impl.p != i2) {
            impl.p = i2;
            float f = impl.o;
            impl.o = f;
            Matrix matrix = impl.z;
            impl.a(f, matrix);
            impl.u.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f != colorStateList) {
            this.f = colorStateList;
            cr3 impl = getImpl();
            ColorStateList colorStateList2 = this.f;
            RippleDrawable rippleDrawable = ((er3) impl).c;
            if (rippleDrawable != null) {
                rippleDrawable.setColor(w34.I(colorStateList2));
            } else if (rippleDrawable != null) {
                n03.h(rippleDrawable, w34.I(colorStateList2));
            }
        }
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().f();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().f();
    }

    public void setShadowPaddingEnabled(boolean z) {
        cr3 impl = getImpl();
        impl.g = z;
        impl.i();
    }

    @Override // defpackage.zh9
    public void setShapeAppearanceModel(@NonNull bh9 bh9Var) {
        getImpl().h(bh9Var);
    }

    public void setShowMotionSpec(@Nullable wn6 wn6Var) {
        getImpl().m = wn6Var;
    }

    public void setShowMotionSpecResource(int i2) {
        setShowMotionSpec(wn6.b(i2, getContext()));
    }

    public void setSize(int i2) {
        this.f1034h = 0;
        if (i2 != this.g) {
            this.g = i2;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.d != colorStateList) {
            this.d = colorStateList;
            k();
        }
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.e != mode) {
            this.e = mode;
            k();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().g();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().g();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().g();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.k != z) {
            this.k = z;
            ((er3) getImpl()).i();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {
        public Rect a;
        public final boolean b;

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pe8.t);
            this.b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean e(Rect rect, View view) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.l;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final void g(c cVar) {
            if (cVar.f206h == 0) {
                cVar.f206h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                w(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof c ? ((c) layoutParams).a instanceof BottomSheetBehavior : false) {
                    x(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List listO = coordinatorLayout.o(floatingActionButton);
            int size = listO.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) listO.get(i4);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof c ? ((c) layoutParams).a instanceof BottomSheetBehavior : false) && x(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (w(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.v(i2, floatingActionButton);
            Rect rect = floatingActionButton.l;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                c cVar = (c) floatingActionButton.getLayoutParams();
                int i5 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) cVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) cVar).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin) {
                    i3 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) cVar).topMargin) {
                    i3 = -rect.top;
                }
                if (i3 != 0) {
                    WeakHashMap weakHashMap = d7b.a;
                    floatingActionButton.offsetTopAndBottom(i3);
                }
                if (i5 != 0) {
                    WeakHashMap weakHashMap2 = d7b.a;
                    floatingActionButton.offsetLeftAndRight(i5);
                }
            }
            return true;
        }

        public final boolean w(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            c cVar = (c) floatingActionButton.getLayoutParams();
            if (!this.b || cVar.f != appBarLayout.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (this.a == null) {
                this.a = new Rect();
            }
            Rect rect = this.a;
            hf2.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.g(null, false);
                return true;
            }
            floatingActionButton.l(null, false);
            return true;
        }

        public final boolean x(View view, FloatingActionButton floatingActionButton) {
            c cVar = (c) floatingActionButton.getLayoutParams();
            if (!this.b || cVar.f != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((c) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.g(null, false);
                return true;
            }
            floatingActionButton.l(null, false);
            return true;
        }

        public BaseBehavior() {
            this.b = true;
        }
    }

    public void setRippleColor(int i2) {
        setRippleColor(ColorStateList.valueOf(i2));
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }
}
