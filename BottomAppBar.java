package com.google.android.material.bottomappbar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.c;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.newleaf.app.android.victor.R;
import defpackage.bh9;
import defpackage.d7b;
import defpackage.f94;
import defpackage.g96;
import defpackage.h0;
import defpackage.hl9;
import defpackage.ho;
import defpackage.iw2;
import defpackage.jna;
import defpackage.jr0;
import defpackage.k53;
import defpackage.lb0;
import defpackage.lu0;
import defpackage.n03;
import defpackage.oz6;
import defpackage.pe8;
import defpackage.r6b;
import defpackage.tq0;
import defpackage.uq0;
import defpackage.wq0;
import defpackage.wt9;
import defpackage.x09;
import defpackage.xq0;
import defpackage.yk7;
import defpackage.yq0;
import defpackage.zq0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class BottomAppBar extends Toolbar implements androidx.coordinatorlayout.widget.a {
    public static final /* synthetic */ int u0 = 0;
    public Integer U;
    public final g96 V;
    public AnimatorSet W;
    public AnimatorSet a0;
    public int b0;
    public int c0;
    public int d0;
    public final int e0;
    public int f0;
    public int g0;
    public final boolean h0;
    public boolean i0;
    public final boolean j0;
    public final boolean k0;
    public final boolean l0;
    public boolean m0;
    public boolean n0;
    public Behavior o0;
    public int p0;
    public int q0;
    public int r0;
    public final uq0 s0;
    public final oz6 t0;

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_MaterialComponents_BottomAppBar), attributeSet, i2);
        g96 g96Var = new g96();
        this.V = g96Var;
        int i3 = 0;
        this.m0 = false;
        this.n0 = true;
        this.s0 = new uq0(this, i3);
        this.t0 = new oz6(this, 11);
        Context context2 = getContext();
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.e, i2, R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList colorStateListN = jr0.n(context2, typedArrayL, 1);
        if (typedArrayL.hasValue(12)) {
            setNavigationIconTint(typedArrayL.getColor(12, -1));
        }
        int dimensionPixelSize = typedArrayL.getDimensionPixelSize(2, 0);
        float dimensionPixelOffset = typedArrayL.getDimensionPixelOffset(7, 0);
        float dimensionPixelOffset2 = typedArrayL.getDimensionPixelOffset(8, 0);
        float dimensionPixelOffset3 = typedArrayL.getDimensionPixelOffset(9, 0);
        this.b0 = typedArrayL.getInt(3, 0);
        this.c0 = typedArrayL.getInt(6, 0);
        this.d0 = typedArrayL.getInt(5, 1);
        this.h0 = typedArrayL.getBoolean(16, true);
        this.g0 = typedArrayL.getInt(11, 0);
        this.i0 = typedArrayL.getBoolean(10, false);
        this.j0 = typedArrayL.getBoolean(13, false);
        this.k0 = typedArrayL.getBoolean(14, false);
        this.l0 = typedArrayL.getBoolean(15, false);
        this.f0 = typedArrayL.getDimensionPixelOffset(4, -1);
        boolean z = typedArrayL.getBoolean(0, true);
        typedArrayL.recycle();
        this.e0 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        zq0 zq0Var = new zq0(i3);
        zq0Var.j = -1.0f;
        zq0Var.f = dimensionPixelOffset;
        zq0Var.e = dimensionPixelOffset2;
        zq0Var.w(dimensionPixelOffset3);
        zq0Var.f4757i = 0.0f;
        x09 x09Var = new x09();
        x09 x09Var2 = new x09();
        x09 x09Var3 = new x09();
        x09 x09Var4 = new x09();
        h0 h0Var = new h0(0.0f);
        h0 h0Var2 = new h0(0.0f);
        h0 h0Var3 = new h0(0.0f);
        h0 h0Var4 = new h0(0.0f);
        int i4 = 0;
        k53 k53Var = new k53(i4);
        k53 k53Var2 = new k53(i4);
        k53 k53Var3 = new k53(i4);
        bh9 bh9Var = new bh9();
        bh9Var.a = x09Var;
        bh9Var.b = x09Var2;
        bh9Var.c = x09Var3;
        bh9Var.d = x09Var4;
        bh9Var.e = h0Var;
        bh9Var.f = h0Var2;
        bh9Var.g = h0Var3;
        bh9Var.f353h = h0Var4;
        bh9Var.f354i = zq0Var;
        bh9Var.j = k53Var;
        bh9Var.k = k53Var2;
        bh9Var.l = k53Var3;
        g96Var.setShapeAppearanceModel(bh9Var);
        if (z) {
            g96Var.r(2);
        } else {
            g96Var.r(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        Paint.Style style = Paint.Style.FILL;
        g96Var.p();
        g96Var.k(context2);
        setElevation(dimensionPixelSize);
        n03.h(g96Var, colorStateListN);
        WeakHashMap weakHashMap = d7b.a;
        setBackground(g96Var);
        wt9 wt9Var = new wt9(this, 12);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, pe8.w, i2, R.style.Widget_MaterialComponents_BottomAppBar);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.recycle();
        f94.o(this, new iw2(z2, z3, z4, wt9Var));
    }

    public static void L(BottomAppBar bottomAppBar, View view) {
        c cVar = (c) view.getLayoutParams();
        cVar.d = 17;
        int i2 = bottomAppBar.d0;
        if (i2 == 1) {
            cVar.d = 49;
        }
        if (i2 == 0) {
            cVar.d |= 80;
        }
    }

    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.p0;
    }

    private int getFabAlignmentAnimationDuration() {
        return lb0.T(getContext(), R.attr.motionDurationLong2, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return E(this.b0);
    }

    private float getFabTranslationY() {
        if (this.d0 == 1) {
            return -getTopEdgeTreatment().f4756h;
        }
        View viewC = C();
        return viewC != null ? (-((getMeasuredHeight() + getBottomInset()) - viewC.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.q0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public zq0 getTopEdgeTreatment() {
        return (zq0) this.V.a.a.f354i;
    }

    public final View C() {
        if (getParent() instanceof CoordinatorLayout) {
            ArrayList arrayList = (ArrayList) ((hl9) ((CoordinatorLayout) getParent()).b.c).get(this);
            List<View> arrayList2 = arrayList == null ? null : new ArrayList(arrayList);
            if (arrayList2 == null) {
                arrayList2 = Collections.EMPTY_LIST;
            }
            for (View view : arrayList2) {
                if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int D(ActionMenuView actionMenuView, int i2, boolean z) {
        int i3 = 0;
        if (this.g0 != 1 && (i2 != 1 || !z)) {
            return 0;
        }
        boolean zY = f94.y(this);
        int measuredWidth = zY ? getMeasuredWidth() : 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).a & 8388615) == 8388611) {
                measuredWidth = zY ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zY ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i5 = zY ? this.q0 : -this.r0;
        if (getNavigationIcon() == null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!zY) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
            i3 = dimensionPixelOffset;
        }
        return measuredWidth - ((right + i5) + i3);
    }

    public final float E(int i2) {
        boolean zY = f94.y(this);
        if (i2 != 1) {
            return 0.0f;
        }
        View viewC = C();
        int i3 = zY ? this.r0 : this.q0;
        return ((getMeasuredWidth() / 2) - ((this.f0 == -1 || viewC == null) ? this.e0 + i3 : ((viewC.getMeasuredWidth() / 2) + this.f0) + i3)) * (zY ? -1 : 1);
    }

    public final boolean F() {
        View viewC = C();
        FloatingActionButton floatingActionButton = viewC instanceof FloatingActionButton ? (FloatingActionButton) viewC : null;
        return floatingActionButton != null && floatingActionButton.i();
    }

    public final void G(int i2, boolean z) {
        WeakHashMap weakHashMap = d7b.a;
        if (!isLaidOut()) {
            this.m0 = false;
            return;
        }
        AnimatorSet animatorSet = this.a0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!F()) {
            i2 = 0;
            z = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        int i3 = 2;
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - D(actionMenuView, i2, z)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                objectAnimatorOfFloat2.addListener(new xq0(this, actionMenuView, i2, z));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.a0 = animatorSet3;
        animatorSet3.addListener(new uq0(this, i3));
        this.a0.start();
    }

    public final void H() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.a0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (F()) {
            K(actionMenuView, this.b0, this.n0, false);
        } else {
            K(actionMenuView, 0, false, false);
        }
    }

    public final void I() {
        getTopEdgeTreatment().f4757i = getFabTranslationX();
        this.V.o((this.n0 && F() && this.d0 == 1) ? 1.0f : 0.0f);
        View viewC = C();
        if (viewC != null) {
            viewC.setTranslationY(getFabTranslationY());
            viewC.setTranslationX(getFabTranslationX());
        }
    }

    public final void J(int i2) {
        float f = i2;
        if (f != getTopEdgeTreatment().g) {
            getTopEdgeTreatment().g = f;
            this.V.invalidateSelf();
        }
    }

    public final void K(ActionMenuView actionMenuView, int i2, boolean z, boolean z2) {
        yq0 yq0Var = new yq0(this, actionMenuView, i2, z);
        if (z2) {
            actionMenuView.post(yq0Var);
        } else {
            yq0Var.run();
        }
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.V.a.e;
    }

    @Override // androidx.coordinatorlayout.widget.a
    @NonNull
    public Behavior getBehavior() {
        if (this.o0 == null) {
            this.o0 = new Behavior();
        }
        return this.o0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f4756h;
    }

    public int getFabAlignmentMode() {
        return this.b0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f0;
    }

    public int getFabAnchorMode() {
        return this.d0;
    }

    public int getFabAnimationMode() {
        return this.c0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().e;
    }

    public boolean getHideOnScroll() {
        return this.i0;
    }

    public int getMenuAlignmentMode() {
        return this.g0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lu0.w0(this, this.V);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            AnimatorSet animatorSet = this.a0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.W;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            I();
            View viewC = C();
            if (viewC != null) {
                WeakHashMap weakHashMap = d7b.a;
                if (viewC.isLaidOut()) {
                    viewC.post(new tq0(0, viewC));
                }
            }
        }
        H();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.b0 = savedState.a;
        this.n0 = savedState.b;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.b0;
        savedState.b = this.n0;
        return savedState;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        n03.h(this.V, colorStateList);
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().w(f);
            this.V.invalidateSelf();
            I();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        g96 g96Var = this.V;
        g96Var.m(f);
        int iH = g96Var.a.o - g96Var.h();
        Behavior behavior = getBehavior();
        behavior.f1004h = iH;
        if (behavior.g == 1) {
            setTranslationY(behavior.f + iH);
        }
    }

    public void setFabAlignmentMode(int i2) {
        int i3 = 1;
        this.m0 = true;
        G(i2, this.n0);
        if (this.b0 != i2) {
            WeakHashMap weakHashMap = d7b.a;
            if (isLaidOut()) {
                AnimatorSet animatorSet = this.W;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.c0 == 1) {
                    View viewC = C();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC instanceof FloatingActionButton ? (FloatingActionButton) viewC : null, "translationX", E(i2));
                    objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    View viewC2 = C();
                    FloatingActionButton floatingActionButton = viewC2 instanceof FloatingActionButton ? (FloatingActionButton) viewC2 : null;
                    if (floatingActionButton != null && !floatingActionButton.h()) {
                        floatingActionButton.g(new wq0(this, i2), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.setInterpolator(lb0.U(getContext(), R.attr.motionEasingEmphasizedInterpolator, ho.a));
                this.W = animatorSet2;
                animatorSet2.addListener(new uq0(this, i3));
                this.W.start();
            }
        }
        this.b0 = i2;
    }

    public void setFabAlignmentModeEndMargin(int i2) {
        if (this.f0 != i2) {
            this.f0 = i2;
            I();
        }
    }

    public void setFabAnchorMode(int i2) {
        this.d0 = i2;
        I();
        View viewC = C();
        if (viewC != null) {
            L(this, viewC);
            viewC.requestLayout();
            this.V.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i2) {
        this.c0 = i2;
    }

    public void setFabCornerSize(float f) {
        if (f != getTopEdgeTreatment().j) {
            getTopEdgeTreatment().j = f;
            this.V.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().f = f;
            this.V.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().e = f;
            this.V.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.i0 = z;
    }

    public void setMenuAlignmentMode(int i2) {
        if (this.g0 != i2) {
            this.g0 = i2;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                K(actionMenuView, this.b0, F(), false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null && this.U != null) {
            drawable = drawable.mutate();
            n03.g(drawable, this.U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i2) {
        this.U = Integer.valueOf(i2);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
        public final Rect j;
        public WeakReference k;
        public int l;
        public final a m;

        public Behavior() {
            this.m = new a(this);
            this.j = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i2) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.k = new WeakReference(bottomAppBar);
            int i3 = BottomAppBar.u0;
            View viewC = bottomAppBar.C();
            if (viewC != null) {
                WeakHashMap weakHashMap = d7b.a;
                if (!viewC.isLaidOut()) {
                    BottomAppBar.L(bottomAppBar, viewC);
                    this.l = ((ViewGroup.MarginLayoutParams) ((c) viewC.getLayoutParams())).bottomMargin;
                    if (viewC instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewC;
                        if (bottomAppBar.d0 == 0 && bottomAppBar.h0) {
                            r6b.s(floatingActionButton, 0.0f);
                            floatingActionButton.setCompatElevation(0.0f);
                        }
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.c(bottomAppBar.s0);
                        floatingActionButton.d(new uq0(bottomAppBar, 3));
                        floatingActionButton.e(bottomAppBar.t0);
                    }
                    viewC.addOnLayoutChangeListener(this.m);
                    bottomAppBar.I();
                }
            }
            coordinatorLayout.v(i2, bottomAppBar);
            super.l(coordinatorLayout, bottomAppBar, i2);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.t(coordinatorLayout, bottomAppBar, view2, view3, i2, i3);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.m = new a(this);
            this.j = new Rect();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();
        public int a;
        public boolean b;

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }
}
