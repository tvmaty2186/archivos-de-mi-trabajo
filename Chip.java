package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import defpackage.a96;
import defpackage.bh9;
import defpackage.d7b;
import defpackage.d9a;
import defpackage.eg0;
import defpackage.f94;
import defpackage.g61;
import defpackage.h61;
import defpackage.i61;
import defpackage.j61;
import defpackage.jna;
import defpackage.jr0;
import defpackage.jx6;
import defpackage.k4;
import defpackage.k61;
import defpackage.lu0;
import defpackage.n9a;
import defpackage.nk0;
import defpackage.o03;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.q9a;
import defpackage.r6b;
import defpackage.w34;
import defpackage.wn6;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zh9;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class Chip extends AppCompatCheckBox implements zh9, Checkable {
    public static final Rect x = new Rect();
    public static final int[] y = {R.attr.state_selected};
    public static final int[] z = {R.attr.state_checkable};
    public k61 e;
    public InsetDrawable f;
    public RippleDrawable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f1021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f1022i;
    public a96 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public CharSequence r;
    public final j61 s;
    public boolean t;
    public final Rect u;
    public final RectF v;
    public final h61 w;

    public Chip(Context context, AttributeSet attributeSet, int i2) {
        int resourceId;
        super(yk7.k0(context, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i2);
        this.u = new Rect();
        this.v = new RectF();
        int i3 = 0;
        this.w = new h61(this, i3);
        Context context2 = getContext();
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                zg0.v("Please set left drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                zg0.v("Please set start drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                zg0.v("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                zg0.v("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                zg0.v("Chip does not support multi-line text");
                throw null;
            }
            attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
        }
        k61 k61Var = new k61(context2, attributeSet, i2);
        Context context3 = k61Var.f0;
        int[] iArr = pe8.j;
        TypedArray typedArrayL = jna.L(context3, attributeSet, iArr, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        k61Var.F0 = typedArrayL.hasValue(37);
        Context context4 = k61Var.f0;
        ColorStateList colorStateListN = jr0.n(context4, typedArrayL, 24);
        if (k61Var.y != colorStateListN) {
            k61Var.y = colorStateListN;
            k61Var.onStateChange(k61Var.getState());
        }
        ColorStateList colorStateListN2 = jr0.n(context4, typedArrayL, 11);
        if (k61Var.z != colorStateListN2) {
            k61Var.z = colorStateListN2;
            k61Var.onStateChange(k61Var.getState());
        }
        float dimension = typedArrayL.getDimension(19, 0.0f);
        if (k61Var.A != dimension) {
            k61Var.A = dimension;
            k61Var.invalidateSelf();
            k61Var.E();
        }
        if (typedArrayL.hasValue(12)) {
            k61Var.K(typedArrayL.getDimension(12, 0.0f));
        }
        k61Var.P(jr0.n(context4, typedArrayL, 22));
        k61Var.Q(typedArrayL.getDimension(23, 0.0f));
        k61Var.Z(jr0.n(context4, typedArrayL, 36));
        String text = typedArrayL.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(k61Var.F, text);
        q9a q9aVar = k61Var.l0;
        if (!zEquals) {
            k61Var.F = text;
            q9aVar.e = true;
            k61Var.invalidateSelf();
            k61Var.E();
        }
        d9a d9aVar = (!typedArrayL.hasValue(0) || (resourceId = typedArrayL.getResourceId(0, 0)) == 0) ? null : new d9a(context4, resourceId);
        d9aVar.k = typedArrayL.getDimension(1, d9aVar.k);
        q9aVar.c(d9aVar, context4);
        int i4 = typedArrayL.getInt(3, 0);
        if (i4 == 1) {
            k61Var.C0 = TextUtils.TruncateAt.START;
        } else if (i4 == 2) {
            k61Var.C0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i4 == 3) {
            k61Var.C0 = TextUtils.TruncateAt.END;
        }
        k61Var.O(typedArrayL.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            k61Var.O(typedArrayL.getBoolean(15, false));
        }
        k61Var.L(jr0.q(context4, typedArrayL, 14));
        if (typedArrayL.hasValue(17)) {
            k61Var.N(jr0.n(context4, typedArrayL, 17));
        }
        k61Var.M(typedArrayL.getDimension(16, -1.0f));
        k61Var.W(typedArrayL.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            k61Var.W(typedArrayL.getBoolean(26, false));
        }
        k61Var.R(jr0.q(context4, typedArrayL, 25));
        k61Var.V(jr0.n(context4, typedArrayL, 30));
        k61Var.T(typedArrayL.getDimension(28, 0.0f));
        k61Var.G(typedArrayL.getBoolean(6, false));
        k61Var.J(typedArrayL.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            k61Var.J(typedArrayL.getBoolean(8, false));
        }
        k61Var.H(jr0.q(context4, typedArrayL, 7));
        if (typedArrayL.hasValue(9)) {
            k61Var.I(jr0.n(context4, typedArrayL, 9));
        }
        k61Var.V = wn6.a(context4, typedArrayL, 39);
        k61Var.W = wn6.a(context4, typedArrayL, 33);
        float dimension2 = typedArrayL.getDimension(21, 0.0f);
        if (k61Var.X != dimension2) {
            k61Var.X = dimension2;
            k61Var.invalidateSelf();
            k61Var.E();
        }
        k61Var.Y(typedArrayL.getDimension(35, 0.0f));
        k61Var.X(typedArrayL.getDimension(34, 0.0f));
        float dimension3 = typedArrayL.getDimension(41, 0.0f);
        if (k61Var.a0 != dimension3) {
            k61Var.a0 = dimension3;
            k61Var.invalidateSelf();
            k61Var.E();
        }
        float dimension4 = typedArrayL.getDimension(40, 0.0f);
        if (k61Var.b0 != dimension4) {
            k61Var.b0 = dimension4;
            k61Var.invalidateSelf();
            k61Var.E();
        }
        k61Var.U(typedArrayL.getDimension(29, 0.0f));
        k61Var.S(typedArrayL.getDimension(27, 0.0f));
        float dimension5 = typedArrayL.getDimension(13, 0.0f);
        if (k61Var.e0 != dimension5) {
            k61Var.e0 = dimension5;
            k61Var.invalidateSelf();
            k61Var.E();
        }
        k61Var.E0 = typedArrayL.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayL.recycle();
        jna.e(context2, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Chip_Action);
        jna.k(context2, attributeSet, iArr, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Chip_Action);
        this.o = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.q = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(f94.p(48, getContext()))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(k61Var);
        WeakHashMap weakHashMap = d7b.a;
        k61Var.m(r6b.i(this));
        jna.e(context2, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Chip_Action);
        jna.k(context2, attributeSet, iArr, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.s = new j61(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new i61(this, i3));
        }
        setChecked(this.k);
        setText(k61Var.F);
        setEllipsize(k61Var.C0);
        h();
        if (!this.e.D0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.o) {
            setMinHeight(this.q);
        }
        this.p = getLayoutDirection();
        super.setOnCheckedChangeListener(new g61(this, i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.v;
        rectF.setEmpty();
        if (d() && this.f1021h != null) {
            k61 k61Var = this.e;
            Rect bounds = k61Var.getBounds();
            rectF.setEmpty();
            if (k61Var.c0()) {
                float f = k61Var.e0 + k61Var.d0 + k61Var.P + k61Var.c0 + k61Var.b0;
                if (o03.a(k61Var) == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i2 = (int) closeIconTouchBounds.left;
        int i3 = (int) closeIconTouchBounds.top;
        int i4 = (int) closeIconTouchBounds.right;
        int i5 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.u;
        rect.set(i2, i3, i4, i5);
        return rect;
    }

    @Nullable
    private d9a getTextAppearance() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.l0.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.m != z2) {
            this.m = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.l != z2) {
            this.l = z2;
            refreshDrawableState();
        }
    }

    public final void c(int i2) {
        this.q = i2;
        if (!this.o) {
            InsetDrawable insetDrawable = this.f;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i2 - ((int) this.e.A));
        int iMax2 = Math.max(0, i2 - this.e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i3 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i4 = iMax > 0 ? iMax / 2 : 0;
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            if (rect.top == i4 && rect.bottom == i4 && rect.left == i3 && rect.right == i3) {
                f();
                return;
            }
        }
        if (getMinHeight() != i2) {
            setMinHeight(i2);
        }
        if (getMinWidth() != i2) {
            setMinWidth(i2);
        }
        this.f = new InsetDrawable((Drawable) this.e, i3, i4, i3, i4);
        f();
    }

    public final boolean d() {
        k61 k61Var = this.e;
        if (k61Var == null) {
            return false;
        }
        Drawable drawable = k61Var.M;
        if (drawable == null) {
            drawable = null;
        }
        return drawable != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.t) {
            return this.s.n(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        j61 j61Var = this.s;
        if (!j61Var.o(keyEvent) || j61Var.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i2;
        int i3;
        super.drawableStateChanged();
        k61 k61Var = this.e;
        boolean zF = false;
        if (k61Var != null && k61.D(k61Var.M)) {
            k61 k61Var2 = this.e;
            ?? IsEnabled = isEnabled();
            if (this.n) {
                i2 = IsEnabled;
                i2 = IsEnabled + 1;
            }
            i2 = IsEnabled;
            int i4 = i2;
            if (this.m) {
                i4 = i2 + 1;
            }
            int i5 = i4;
            if (this.l) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (isChecked()) {
                i6 = i5 + 1;
            }
            int[] iArr = new int[i6];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (this.n) {
                iArr[i3] = 16842908;
                i3++;
            }
            if (this.m) {
                iArr[i3] = 16843623;
                i3++;
            }
            if (this.l) {
                iArr[i3] = 16842919;
                i3++;
            }
            if (isChecked()) {
                iArr[i3] = 16842913;
            }
            if (!Arrays.equals(k61Var2.z0, iArr)) {
                k61Var2.z0 = iArr;
                if (k61Var2.c0()) {
                    zF = k61Var2.F(k61Var2.getState(), iArr);
                }
            }
        }
        if (zF) {
            invalidate();
        }
    }

    public final void e() {
        k61 k61Var;
        if (!d() || (k61Var = this.e) == null || !k61Var.L || this.f1021h == null) {
            d7b.o(this, null);
            this.t = false;
        } else {
            d7b.o(this, this.s);
            this.t = true;
        }
    }

    public final void f() {
        this.g = new RippleDrawable(w34.I(this.e.E), getBackgroundDrawable(), null);
        this.e.getClass();
        RippleDrawable rippleDrawable = this.g;
        WeakHashMap weakHashMap = d7b.a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        k61 k61Var;
        if (TextUtils.isEmpty(getText()) || (k61Var = this.e) == null) {
            return;
        }
        int iA = (int) (k61Var.A() + k61Var.e0 + k61Var.b0);
        k61 k61Var2 = this.e;
        int iZ = (int) (k61Var2.z() + k61Var2.X + k61Var2.a0);
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            iZ += rect.left;
            iA += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = d7b.a;
        setPaddingRelative(iZ, paddingTop, iA, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.r)) {
            return this.r;
        }
        k61 k61Var = this.e;
        if (k61Var == null || !k61Var.R) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).f1023h.d) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f;
        return insetDrawable == null ? this.e : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.T;
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.U;
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return Math.max(0.0f, k61Var.B());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.e;
    }

    public float getChipEndPadding() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.e0;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        Drawable drawable;
        k61 k61Var = this.e;
        if (k61Var == null || (drawable = k61Var.H) == null) {
            return null;
        }
        return drawable;
    }

    public float getChipIconSize() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.J;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.I;
        }
        return null;
    }

    public float getChipMinHeight() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.X;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        Drawable drawable;
        k61 k61Var = this.e;
        if (k61Var == null || (drawable = k61Var.M) == null) {
            return null;
        }
        return drawable;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.c0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.O;
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.C0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.t) {
            j61 j61Var = this.s;
            if (j61Var.l == 1 || j61Var.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    @Nullable
    public wn6 getHideMotionSpec() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.W;
        }
        return null;
    }

    public float getIconEndPadding() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.Y;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.E;
        }
        return null;
    }

    @NonNull
    public bh9 getShapeAppearanceModel() {
        return this.e.a.a;
    }

    @Nullable
    public wn6 getShowMotionSpec() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.V;
        }
        return null;
    }

    public float getTextEndPadding() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        k61 k61Var = this.e;
        if (k61Var != null) {
            return k61Var.a0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        k61 k61Var = this.e;
        if (k61Var != null) {
            paint.drawableState = k61Var.getState();
        }
        d9a textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.w);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lu0.w0(this, this.e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, y);
        }
        k61 k61Var = this.e;
        if (k61Var != null && k61Var.R) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z2, int i2, Rect rect) {
        super.onFocusChanged(z2, i2, rect);
        if (this.t) {
            this.s.u(z2, i2, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        k61 k61Var = this.e;
        int i3 = 0;
        accessibilityNodeInfo.setCheckable(k61Var != null && k61Var.R);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.c) {
                int i4 = 0;
                while (true) {
                    if (i3 >= chipGroup.getChildCount()) {
                        i4 = -1;
                        break;
                    }
                    View childAt = chipGroup.getChildAt(i3);
                    if ((childAt instanceof Chip) && chipGroup.getChildAt(i3).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    i3++;
                }
                i2 = i4;
            } else {
                i2 = -1;
            }
            Object tag = getTag(com.newleaf.app.android.victor.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) k4.a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i2, 1, false, isChecked()).a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i2) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i2);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        if (this.p != i2) {
            this.p = i2;
            g();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.l) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z2 = true;
                }
                z2 = false;
            } else {
                if (this.l) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f1021h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.t) {
                        this.s.A(1, 1);
                    }
                    z2 = true;
                }
                setCloseIconPressed(false);
            }
            z2 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z2 = true;
        } else {
            z2 = false;
        }
        return z2 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackground(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setCheckable(boolean z2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.G(z2);
        }
    }

    public void setCheckableResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.G(k61Var.f0.getResources().getBoolean(i2));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        k61 k61Var = this.e;
        if (k61Var == null) {
            this.k = z2;
        } else if (k61Var.R) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.H(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i2) {
        setCheckedIconVisible(i2);
    }

    public void setCheckedIconResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.H(jx6.p(k61Var.f0, i2));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.I(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.I(pq1.getColorStateList(k61Var.f0, i2));
        }
    }

    public void setCheckedIconVisible(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.J(k61Var.f0.getResources().getBoolean(i2));
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        k61 k61Var = this.e;
        if (k61Var == null || k61Var.z == colorStateList) {
            return;
        }
        k61Var.z = colorStateList;
        k61Var.onStateChange(k61Var.getState());
    }

    public void setChipBackgroundColorResource(int i2) {
        ColorStateList colorStateList;
        k61 k61Var = this.e;
        if (k61Var == null || k61Var.z == (colorStateList = pq1.getColorStateList(k61Var.f0, i2))) {
            return;
        }
        k61Var.z = colorStateList;
        k61Var.onStateChange(k61Var.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.K(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.K(k61Var.f0.getResources().getDimension(i2));
        }
    }

    public void setChipDrawable(@NonNull k61 k61Var) {
        k61 k61Var2 = this.e;
        if (k61Var2 != k61Var) {
            if (k61Var2 != null) {
                k61Var2.B0 = new WeakReference(null);
            }
            this.e = k61Var;
            k61Var.D0 = false;
            k61Var.B0 = new WeakReference(this);
            c(this.q);
        }
    }

    public void setChipEndPadding(float f) {
        k61 k61Var = this.e;
        if (k61Var == null || k61Var.e0 == f) {
            return;
        }
        k61Var.e0 = f;
        k61Var.invalidateSelf();
        k61Var.E();
    }

    public void setChipEndPaddingResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            float dimension = k61Var.f0.getResources().getDimension(i2);
            if (k61Var.e0 != dimension) {
                k61Var.e0 = dimension;
                k61Var.invalidateSelf();
                k61Var.E();
            }
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.L(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i2) {
        setChipIconVisible(i2);
    }

    public void setChipIconResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.L(jx6.p(k61Var.f0, i2));
        }
    }

    public void setChipIconSize(float f) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.M(f);
        }
    }

    public void setChipIconSizeResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.M(k61Var.f0.getResources().getDimension(i2));
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.N(colorStateList);
        }
    }

    public void setChipIconTintResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.N(pq1.getColorStateList(k61Var.f0, i2));
        }
    }

    public void setChipIconVisible(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.O(k61Var.f0.getResources().getBoolean(i2));
        }
    }

    public void setChipMinHeight(float f) {
        k61 k61Var = this.e;
        if (k61Var == null || k61Var.A == f) {
            return;
        }
        k61Var.A = f;
        k61Var.invalidateSelf();
        k61Var.E();
    }

    public void setChipMinHeightResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            float dimension = k61Var.f0.getResources().getDimension(i2);
            if (k61Var.A != dimension) {
                k61Var.A = dimension;
                k61Var.invalidateSelf();
                k61Var.E();
            }
        }
    }

    public void setChipStartPadding(float f) {
        k61 k61Var = this.e;
        if (k61Var == null || k61Var.X == f) {
            return;
        }
        k61Var.X = f;
        k61Var.invalidateSelf();
        k61Var.E();
    }

    public void setChipStartPaddingResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            float dimension = k61Var.f0.getResources().getDimension(i2);
            if (k61Var.X != dimension) {
                k61Var.X = dimension;
                k61Var.invalidateSelf();
                k61Var.E();
            }
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.P(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.P(pq1.getColorStateList(k61Var.f0, i2));
        }
    }

    public void setChipStrokeWidth(float f) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.Q(f);
        }
    }

    public void setChipStrokeWidthResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.Q(k61Var.f0.getResources().getDimension(i2));
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i2) {
        setText(getResources().getString(i2));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.R(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        k61 k61Var = this.e;
        if (k61Var == null || k61Var.Q == charSequence) {
            return;
        }
        nk0 nk0VarC = nk0.c();
        nk0VarC.getClass();
        eg0 eg0Var = n9a.a;
        k61Var.Q = nk0VarC.d(charSequence);
        k61Var.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i2) {
        setCloseIconVisible(i2);
    }

    public void setCloseIconEndPadding(float f) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.S(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.S(k61Var.f0.getResources().getDimension(i2));
        }
    }

    public void setCloseIconResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.R(jx6.p(k61Var.f0, i2));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.T(f);
        }
    }

    public void setCloseIconSizeResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.T(k61Var.f0.getResources().getDimension(i2));
        }
    }

    public void setCloseIconStartPadding(float f) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.U(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.U(k61Var.f0.getResources().getDimension(i2));
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.V(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.V(pq1.getColorStateList(k61Var.f0, i2));
        }
    }

    public void setCloseIconVisible(int i2) {
        setCloseIconVisible(getResources().getBoolean(i2));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            zg0.v("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            zg0.v("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            zg0.v("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            zg0.v("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        if (i2 != 0) {
            zg0.v("Please set start drawable using R.attr#chipIcon.");
        } else if (i4 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        } else {
            zg0.v("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        if (i2 != 0) {
            zg0.v("Please set start drawable using R.attr#chipIcon.");
        } else if (i4 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        } else {
            zg0.v("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.m(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            zg0.v("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.C0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.o = z2;
        c(this.q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i2) {
        if (i2 != 8388627) {
            return;
        }
        super.setGravity(i2);
    }

    public void setHideMotionSpec(@Nullable wn6 wn6Var) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.W = wn6Var;
        }
    }

    public void setHideMotionSpecResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.W = wn6.b(i2, k61Var.f0);
        }
    }

    public void setIconEndPadding(float f) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.X(f);
        }
    }

    public void setIconEndPaddingResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.X(k61Var.f0.getResources().getDimension(i2));
        }
    }

    public void setIconStartPadding(float f) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.Y(f);
        }
    }

    public void setIconStartPaddingResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.Y(k61Var.f0.getResources().getDimension(i2));
        }
    }

    public void setInternalOnCheckedChangeListener(@Nullable a96 a96Var) {
        this.j = a96Var;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
        if (this.e == null) {
            return;
        }
        super.setLayoutDirection(i2);
    }

    @Override // android.widget.TextView
    public void setLines(int i2) {
        if (i2 <= 1) {
            super.setLines(i2);
        } else {
            zg0.v("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i2) {
        if (i2 <= 1) {
            super.setMaxLines(i2);
        } else {
            zg0.v("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i2) {
        super.setMaxWidth(i2);
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.E0 = i2;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i2) {
        if (i2 <= 1) {
            super.setMinLines(i2);
        } else {
            zg0.v("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f1022i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f1021h = onClickListener;
        e();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.Z(colorStateList);
        }
        this.e.getClass();
        f();
    }

    public void setRippleColorResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.Z(pq1.getColorStateList(k61Var.f0, i2));
            this.e.getClass();
            f();
        }
    }

    @Override // defpackage.zh9
    public void setShapeAppearanceModel(@NonNull bh9 bh9Var) {
        this.e.setShapeAppearanceModel(bh9Var);
    }

    public void setShowMotionSpec(@Nullable wn6 wn6Var) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.V = wn6Var;
        }
    }

    public void setShowMotionSpecResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.V = wn6.b(i2, k61Var.f0);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (z2) {
            super.setSingleLine(z2);
        } else {
            zg0.v("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        k61 k61Var = this.e;
        if (k61Var == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(k61Var.D0 ? null : charSequence, bufferType);
        k61 k61Var2 = this.e;
        if (k61Var2 == null || TextUtils.equals(k61Var2.F, charSequence)) {
            return;
        }
        k61Var2.F = charSequence;
        k61Var2.l0.e = true;
        k61Var2.invalidateSelf();
        k61Var2.E();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        k61 k61Var = this.e;
        if (k61Var != null) {
            Context context2 = k61Var.f0;
            k61Var.l0.c(new d9a(context2, i2), context2);
        }
        h();
    }

    public void setTextAppearanceResource(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public void setTextEndPadding(float f) {
        k61 k61Var = this.e;
        if (k61Var == null || k61Var.b0 == f) {
            return;
        }
        k61Var.b0 = f;
        k61Var.invalidateSelf();
        k61Var.E();
    }

    public void setTextEndPaddingResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            float dimension = k61Var.f0.getResources().getDimension(i2);
            if (k61Var.b0 != dimension) {
                k61Var.b0 = dimension;
                k61Var.invalidateSelf();
                k61Var.E();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i2, float f) {
        super.setTextSize(i2, f);
        k61 k61Var = this.e;
        if (k61Var != null) {
            float fApplyDimension = TypedValue.applyDimension(i2, f, getResources().getDisplayMetrics());
            q9a q9aVar = k61Var.l0;
            d9a d9aVar = q9aVar.g;
            if (d9aVar != null) {
                d9aVar.k = fApplyDimension;
                q9aVar.a.setTextSize(fApplyDimension);
                k61Var.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        k61 k61Var = this.e;
        if (k61Var == null || k61Var.a0 == f) {
            return;
        }
        k61Var.a0 = f;
        k61Var.invalidateSelf();
        k61Var.E();
    }

    public void setTextStartPaddingResource(int i2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            float dimension = k61Var.f0.getResources().getDimension(i2);
            if (k61Var.a0 != dimension) {
                k61Var.a0 = dimension;
                k61Var.invalidateSelf();
                k61Var.E();
            }
        }
    }

    public void setCloseIconVisible(boolean z2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.W(z2);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.J(z2);
        }
    }

    public void setChipIconVisible(boolean z2) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.O(z2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            zg0.v("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            zg0.v("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            zg0.v("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            zg0.v("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i2) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
    }

    public void setTextAppearance(@Nullable d9a d9aVar) {
        k61 k61Var = this.e;
        if (k61Var != null) {
            k61Var.l0.c(d9aVar, k61Var.f0);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i2) {
        super.setTextAppearance(i2);
        k61 k61Var = this.e;
        if (k61Var != null) {
            Context context = k61Var.f0;
            k61Var.l0.c(new d9a(context, i2), context);
        }
        h();
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.chipStyle);
    }

    public Chip(Context context) {
        this(context, null);
    }
}
