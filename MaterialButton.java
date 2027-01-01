package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.customview.view.AbsSavedState;
import defpackage.bh9;
import defpackage.d7b;
import defpackage.dv9;
import defpackage.f94;
import defpackage.j2b;
import defpackage.jna;
import defpackage.jr0;
import defpackage.jx6;
import defpackage.lu0;
import defpackage.n03;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.s60;
import defpackage.si5;
import defpackage.t86;
import defpackage.u86;
import defpackage.w34;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zh9;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MaterialButton extends AppCompatButton implements Checkable, zh9 {
    public static final int[] r = {R.attr.state_checkable};
    public static final int[] s = {R.attr.state_checked};
    public final u86 d;
    public final LinkedHashSet e;
    public t86 f;
    public PorterDuff.Mode g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f1011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f1012i;
    public String j;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public int q;

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Button), attributeSet, i2);
        this.e = new LinkedHashSet();
        this.o = false;
        this.p = false;
        Context context2 = getContext();
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.z, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.n = typedArrayL.getDimensionPixelSize(12, 0);
        int i3 = typedArrayL.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.g = f94.D(i3, mode);
        this.f1011h = jr0.n(getContext(), typedArrayL, 14);
        this.f1012i = jr0.q(getContext(), typedArrayL, 10);
        this.q = typedArrayL.getInteger(11, 1);
        this.k = typedArrayL.getDimensionPixelSize(13, 0);
        u86 u86Var = new u86(this, bh9.d(context2, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Button).b());
        this.d = u86Var;
        u86Var.c = typedArrayL.getDimensionPixelOffset(1, 0);
        u86Var.d = typedArrayL.getDimensionPixelOffset(2, 0);
        u86Var.e = typedArrayL.getDimensionPixelOffset(3, 0);
        u86Var.f = typedArrayL.getDimensionPixelOffset(4, 0);
        if (typedArrayL.hasValue(8)) {
            int dimensionPixelSize = typedArrayL.getDimensionPixelSize(8, -1);
            u86Var.g = dimensionPixelSize;
            s60 s60VarG = u86Var.b.g();
            s60VarG.c(dimensionPixelSize);
            u86Var.c(s60VarG.b());
            u86Var.p = true;
        }
        u86Var.f4264h = typedArrayL.getDimensionPixelSize(20, 0);
        u86Var.f4265i = f94.D(typedArrayL.getInt(7, -1), mode);
        u86Var.j = jr0.n(getContext(), typedArrayL, 6);
        u86Var.k = jr0.n(getContext(), typedArrayL, 19);
        u86Var.l = jr0.n(getContext(), typedArrayL, 16);
        u86Var.q = typedArrayL.getBoolean(5, false);
        u86Var.t = typedArrayL.getDimensionPixelSize(9, 0);
        u86Var.r = typedArrayL.getBoolean(21, true);
        WeakHashMap weakHashMap = d7b.a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayL.hasValue(0)) {
            u86Var.o = true;
            setSupportBackgroundTintList(u86Var.j);
            setSupportBackgroundTintMode(u86Var.f4265i);
        } else {
            u86Var.e();
        }
        setPaddingRelative(paddingStart + u86Var.c, paddingTop + u86Var.e, paddingEnd + u86Var.d, paddingBottom + u86Var.f);
        typedArrayL.recycle();
        setCompoundDrawablePadding(this.n);
        c(this.f1012i != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i2 = 0; i2 < lineCount; i2++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i2));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        u86 u86Var = this.d;
        return (u86Var == null || u86Var.o) ? false : true;
    }

    public final void b() {
        int i2 = this.q;
        if (i2 == 1 || i2 == 2) {
            setCompoundDrawablesRelative(this.f1012i, null, null, null);
            return;
        }
        if (i2 == 3 || i2 == 4) {
            setCompoundDrawablesRelative(null, null, this.f1012i, null);
        } else if (i2 == 16 || i2 == 32) {
            setCompoundDrawablesRelative(null, this.f1012i, null, null);
        }
    }

    public final void c(boolean z) {
        Drawable drawable = this.f1012i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f1012i = drawableMutate;
            n03.h(drawableMutate, this.f1011h);
            PorterDuff.Mode mode = this.g;
            if (mode != null) {
                n03.i(this.f1012i, mode);
            }
            int intrinsicWidth = this.k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f1012i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f1012i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f1012i;
            int i2 = this.l;
            int i3 = this.m;
            drawable2.setBounds(i2, i3, intrinsicWidth + i2, intrinsicHeight + i3);
            this.f1012i.setVisible(true, z);
        }
        if (z) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i4 = this.q;
        if (((i4 == 1 || i4 == 2) && drawable3 != this.f1012i) || (((i4 == 3 || i4 == 4) && drawable5 != this.f1012i) || ((i4 == 16 || i4 == 32) && drawable4 != this.f1012i))) {
            b();
        }
    }

    public final void d(int i2, int i3) {
        if (this.f1012i == null || getLayout() == null) {
            return;
        }
        int i4 = this.q;
        if (i4 != 1 && i4 != 2 && i4 != 3 && i4 != 4) {
            if (i4 == 16 || i4 == 32) {
                this.l = 0;
                if (i4 == 16) {
                    this.m = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f1012i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i3 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.n) - getPaddingBottom()) / 2);
                if (this.m != iMax) {
                    this.m = iMax;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i5 = this.q;
        if (i5 == 1 || i5 == 3 || ((i5 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i5 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.l = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f1012i.getIntrinsicWidth();
        }
        int textLayoutWidth = i2 - getTextLayoutWidth();
        WeakHashMap weakHashMap = d7b.a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.n) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.q == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.l != paddingEnd) {
            this.l = paddingEnd;
            c(false);
        }
    }

    @NonNull
    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.j)) {
            return this.j;
        }
        u86 u86Var = this.d;
        return ((u86Var == null || !u86Var.q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.d.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f1012i;
    }

    public int getIconGravity() {
        return this.q;
    }

    public int getIconPadding() {
        return this.n;
    }

    public int getIconSize() {
        return this.k;
    }

    public ColorStateList getIconTint() {
        return this.f1011h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.g;
    }

    public int getInsetBottom() {
        return this.d.f;
    }

    public int getInsetTop() {
        return this.d.e;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (a()) {
            return this.d.l;
        }
        return null;
    }

    @NonNull
    public bh9 getShapeAppearanceModel() {
        if (a()) {
            return this.d.b;
        }
        j2b.h("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.d.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.d.f4264h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.d.j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.d.f4265i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.o;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            lu0.w0(this, this.d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        u86 u86Var = this.d;
        if (u86Var != null && u86Var.q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, r);
        }
        if (this.o) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.o);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        u86 u86Var = this.d;
        accessibilityNodeInfo.setCheckable(u86Var != null && u86Var.q);
        accessibilityNodeInfo.setChecked(this.o);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.a);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.o;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.d.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f1012i != null) {
            if (this.f1012i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(@Nullable String str) {
        this.j = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        if (!a()) {
            super.setBackgroundColor(i2);
            return;
        }
        u86 u86Var = this.d;
        if (u86Var.b(false) != null) {
            u86Var.b(false).setTint(i2);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        u86 u86Var = this.d;
        u86Var.o = true;
        MaterialButton materialButton = u86Var.a;
        materialButton.setSupportBackgroundTintList(u86Var.j);
        materialButton.setSupportBackgroundTintMode(u86Var.f4265i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i2) {
        setBackgroundDrawable(i2 != 0 ? jx6.p(getContext(), i2) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (a()) {
            this.d.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        u86 u86Var = this.d;
        if (u86Var == null || !u86Var.q || !isEnabled() || this.o == z) {
            return;
        }
        this.o = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z2 = this.o;
            if (!materialButtonToggleGroup.f) {
                materialButtonToggleGroup.b(getId(), z2);
            }
        }
        if (this.p) {
            return;
        }
        this.p = true;
        Iterator it = this.e.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
        this.p = false;
    }

    public void setCornerRadius(int i2) {
        if (a()) {
            u86 u86Var = this.d;
            if (u86Var.p && u86Var.g == i2) {
                return;
            }
            u86Var.g = i2;
            u86Var.p = true;
            s60 s60VarG = u86Var.b.g();
            s60VarG.c(i2);
            u86Var.c(s60VarG.b());
        }
    }

    public void setCornerRadiusResource(int i2) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i2));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (a()) {
            this.d.b(false).m(f);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.f1012i != drawable) {
            this.f1012i = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i2) {
        if (this.q != i2) {
            this.q = i2;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i2) {
        if (this.n != i2) {
            this.n = i2;
            setCompoundDrawablePadding(i2);
        }
    }

    public void setIconResource(int i2) {
        setIcon(i2 != 0 ? jx6.p(getContext(), i2) : null);
    }

    public void setIconSize(int i2) {
        if (i2 < 0) {
            zg0.p("iconSize cannot be less than 0");
        } else if (this.k != i2) {
            this.k = i2;
            c(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f1011h != colorStateList) {
            this.f1011h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.g != mode) {
            this.g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i2) {
        setIconTint(pq1.getColorStateList(getContext(), i2));
    }

    public void setInsetBottom(int i2) {
        u86 u86Var = this.d;
        u86Var.d(u86Var.e, i2);
    }

    public void setInsetTop(int i2) {
        u86 u86Var = this.d;
        u86Var.d(i2, u86Var.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(@Nullable t86 t86Var) {
        this.f = t86Var;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        t86 t86Var = this.f;
        if (t86Var != null) {
            ((MaterialButtonToggleGroup) ((si5) t86Var).b).invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (a()) {
            u86 u86Var = this.d;
            MaterialButton materialButton = u86Var.a;
            if (u86Var.l != colorStateList) {
                u86Var.l = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(w34.I(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i2) {
        if (a()) {
            setRippleColor(pq1.getColorStateList(getContext(), i2));
        }
    }

    @Override // defpackage.zh9
    public void setShapeAppearanceModel(@NonNull bh9 bh9Var) {
        if (a()) {
            this.d.c(bh9Var);
        } else {
            j2b.h("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (a()) {
            u86 u86Var = this.d;
            u86Var.n = z;
            u86Var.f();
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (a()) {
            u86 u86Var = this.d;
            if (u86Var.k != colorStateList) {
                u86Var.k = colorStateList;
                u86Var.f();
            }
        }
    }

    public void setStrokeColorResource(int i2) {
        if (a()) {
            setStrokeColor(pq1.getColorStateList(getContext(), i2));
        }
    }

    public void setStrokeWidth(int i2) {
        if (a()) {
            u86 u86Var = this.d;
            if (u86Var.f4264h != i2) {
                u86Var.f4264h = i2;
                u86Var.f();
            }
        }
    }

    public void setStrokeWidthResource(int i2) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i2));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        u86 u86Var = this.d;
        if (u86Var.j != colorStateList) {
            u86Var.j = colorStateList;
            if (u86Var.b(false) != null) {
                n03.h(u86Var.b(false), u86Var.j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        u86 u86Var = this.d;
        if (u86Var.f4265i != mode) {
            u86Var.f4265i = mode;
            if (u86Var.b(false) == null || u86Var.f4265i == null) {
                return;
            }
            n03.i(u86Var.b(false), u86Var.f4265i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i2) {
        super.setTextAlignment(i2);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.d.r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.o);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public boolean a;

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            readFromParcel(parcel);
        }

        private void readFromParcel(@NonNull Parcel parcel) {
            this.a = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.a ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context) {
        this(context, null);
    }
}
