package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import defpackage.bh9;
import defpackage.g96;
import defpackage.jna;
import defpackage.jr0;
import defpackage.jx6;
import defpackage.lb0;
import defpackage.lu0;
import defpackage.n03;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.s60;
import defpackage.x86;
import defpackage.yk7;
import defpackage.z86;
import defpackage.zh9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MaterialCardView extends CardView implements Checkable, zh9 {
    public static final int[] k = {R.attr.state_checkable};
    public static final int[] l = {R.attr.state_checked};
    public static final int[] m = {com.newleaf.app.android.victor.R.attr.state_dragged};
    public final z86 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1016i;
    public boolean j;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_CardView), attributeSet, i2);
        this.f1016i = false;
        this.j = false;
        this.f1015h = true;
        TypedArray typedArrayL = jna.L(getContext(), attributeSet, pe8.D, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_CardView, new int[0]);
        z86 z86Var = new z86(this, attributeSet, i2);
        this.g = z86Var;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        g96 g96Var = z86Var.c;
        g96Var.n(cardBackgroundColor);
        z86Var.b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        z86Var.l();
        MaterialCardView materialCardView = z86Var.a;
        ColorStateList colorStateListN = jr0.n(materialCardView.getContext(), typedArrayL, 11);
        z86Var.n = colorStateListN;
        if (colorStateListN == null) {
            z86Var.n = ColorStateList.valueOf(-1);
        }
        z86Var.f4706h = typedArrayL.getDimensionPixelSize(12, 0);
        boolean z = typedArrayL.getBoolean(0, false);
        z86Var.s = z;
        materialCardView.setLongClickable(z);
        z86Var.l = jr0.n(materialCardView.getContext(), typedArrayL, 6);
        z86Var.g(jr0.q(materialCardView.getContext(), typedArrayL, 2));
        z86Var.f = typedArrayL.getDimensionPixelSize(5, 0);
        z86Var.e = typedArrayL.getDimensionPixelSize(4, 0);
        z86Var.g = typedArrayL.getInteger(3, 8388661);
        ColorStateList colorStateListN2 = jr0.n(materialCardView.getContext(), typedArrayL, 7);
        z86Var.k = colorStateListN2;
        if (colorStateListN2 == null) {
            z86Var.k = ColorStateList.valueOf(lb0.y(com.newleaf.app.android.victor.R.attr.colorControlHighlight, materialCardView));
        }
        ColorStateList colorStateListN3 = jr0.n(materialCardView.getContext(), typedArrayL, 1);
        colorStateListN3 = colorStateListN3 == null ? ColorStateList.valueOf(0) : colorStateListN3;
        g96 g96Var2 = z86Var.d;
        g96Var2.n(colorStateListN3);
        RippleDrawable rippleDrawable = z86Var.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(z86Var.k);
        }
        g96Var.m(materialCardView.getCardElevation());
        float f = z86Var.f4706h;
        ColorStateList colorStateList = z86Var.n;
        g96Var2.t(f);
        g96Var2.s(colorStateList);
        materialCardView.setBackgroundInternal(z86Var.d(g96Var));
        Drawable drawableC = z86Var.j() ? z86Var.c() : g96Var2;
        z86Var.f4707i = drawableC;
        materialCardView.setForeground(z86Var.d(drawableC));
        typedArrayL.recycle();
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.g.c.getBounds());
        return rectF;
    }

    public final void b() {
        z86 z86Var;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (z86Var = this.g).o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i2 = bounds.bottom;
        z86Var.o.setBounds(bounds.left, bounds.top, bounds.right, i2 - 1);
        z86Var.o.setBounds(bounds.left, bounds.top, bounds.right, i2);
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.g.c.a.c;
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.g.d.a.c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.g.j;
    }

    public int getCheckedIconGravity() {
        return this.g.g;
    }

    public int getCheckedIconMargin() {
        return this.g.e;
    }

    public int getCheckedIconSize() {
        return this.g.f;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.g.l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.g.b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.g.b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.g.b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.g.b.top;
    }

    public float getProgress() {
        return this.g.c.a.f2750i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.g.c.i();
    }

    public ColorStateList getRippleColor() {
        return this.g.k;
    }

    @NonNull
    public bh9 getShapeAppearanceModel() {
        return this.g.m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.g.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.g.n;
    }

    public int getStrokeWidth() {
        return this.g.f4706h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f1016i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z86 z86Var = this.g;
        z86Var.k();
        lu0.w0(this, z86Var.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 3);
        z86 z86Var = this.g;
        if (z86Var != null && z86Var.s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, k);
        }
        if (this.f1016i) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, l);
        }
        if (this.j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, m);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f1016i);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        z86 z86Var = this.g;
        accessibilityNodeInfo.setCheckable(z86Var != null && z86Var.s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f1016i);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.g.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f1015h) {
            z86 z86Var = this.g;
            if (!z86Var.r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                z86Var.r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i2) {
        this.g.c.n(ColorStateList.valueOf(i2));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        z86 z86Var = this.g;
        z86Var.c.m(z86Var.a.getCardElevation());
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        g96 g96Var = this.g.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        g96Var.n(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.g.s = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f1016i != z) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.g.g(drawable);
    }

    public void setCheckedIconGravity(int i2) {
        z86 z86Var = this.g;
        if (z86Var.g != i2) {
            z86Var.g = i2;
            MaterialCardView materialCardView = z86Var.a;
            z86Var.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i2) {
        this.g.e = i2;
    }

    public void setCheckedIconMarginResource(int i2) {
        if (i2 != -1) {
            this.g.e = getResources().getDimensionPixelSize(i2);
        }
    }

    public void setCheckedIconResource(int i2) {
        this.g.g(jx6.p(getContext(), i2));
    }

    public void setCheckedIconSize(int i2) {
        this.g.f = i2;
    }

    public void setCheckedIconSizeResource(int i2) {
        if (i2 != 0) {
            this.g.f = getResources().getDimensionPixelSize(i2);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        z86 z86Var = this.g;
        z86Var.l = colorStateList;
        Drawable drawable = z86Var.j;
        if (drawable != null) {
            n03.h(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        z86 z86Var = this.g;
        if (z86Var != null) {
            z86Var.k();
        }
    }

    public void setDragged(boolean z) {
        if (this.j != z) {
            this.j = z;
            refreshDrawableState();
            b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.g.m();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        z86 z86Var = this.g;
        z86Var.m();
        z86Var.l();
    }

    public void setProgress(float f) {
        z86 z86Var = this.g;
        z86Var.c.o(f);
        g96 g96Var = z86Var.d;
        if (g96Var != null) {
            g96Var.o(f);
        }
        g96 g96Var2 = z86Var.q;
        if (g96Var2 != null) {
            g96Var2.o(f);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        z86 z86Var = this.g;
        s60 s60VarG = z86Var.m.g();
        s60VarG.c(f);
        z86Var.h(s60VarG.b());
        z86Var.f4707i.invalidateSelf();
        if (z86Var.i() || (z86Var.a.getPreventCornerOverlap() && !z86Var.c.l())) {
            z86Var.l();
        }
        if (z86Var.i()) {
            z86Var.m();
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        z86 z86Var = this.g;
        z86Var.k = colorStateList;
        RippleDrawable rippleDrawable = z86Var.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i2) {
        ColorStateList colorStateList = pq1.getColorStateList(getContext(), i2);
        z86 z86Var = this.g;
        z86Var.k = colorStateList;
        RippleDrawable rippleDrawable = z86Var.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    @Override // defpackage.zh9
    public void setShapeAppearanceModel(@NonNull bh9 bh9Var) {
        setClipToOutline(bh9Var.f(getBoundsAsRectF()));
        this.g.h(bh9Var);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        z86 z86Var = this.g;
        if (z86Var.n != colorStateList) {
            z86Var.n = colorStateList;
            g96 g96Var = z86Var.d;
            g96Var.t(z86Var.f4706h);
            g96Var.s(colorStateList);
        }
        invalidate();
    }

    public void setStrokeWidth(int i2) {
        z86 z86Var = this.g;
        if (i2 != z86Var.f4706h) {
            z86Var.f4706h = i2;
            g96 g96Var = z86Var.d;
            ColorStateList colorStateList = z86Var.n;
            g96Var.t(i2);
            g96Var.s(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        z86 z86Var = this.g;
        z86Var.m();
        z86Var.l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        z86 z86Var = this.g;
        if (z86Var != null && z86Var.s && isEnabled()) {
            this.f1016i = !this.f1016i;
            refreshDrawableState();
            b();
            z86Var.f(this.f1016i, true);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.g.c.n(colorStateList);
    }

    public void setOnCheckedChangeListener(@Nullable x86 x86Var) {
    }

    public void setStrokeColor(int i2) {
        setStrokeColor(ColorStateList.valueOf(i2));
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.materialCardViewStyle);
    }
}
