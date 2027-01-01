package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import com.newleaf.app.android.victor.R;
import defpackage.ce1;
import defpackage.f94;
import defpackage.jna;
import defpackage.jw;
import defpackage.jx6;
import defpackage.n03;
import defpackage.nk;
import defpackage.pe8;
import defpackage.yk7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialSwitch extends SwitchCompat {
    public static final int[] j0 = {R.attr.state_with_icon};
    public Drawable T;
    public Drawable U;
    public int V;
    public Drawable W;
    public Drawable a0;
    public ColorStateList b0;
    public ColorStateList c0;
    public PorterDuff.Mode d0;
    public ColorStateList e0;
    public ColorStateList f0;
    public PorterDuff.Mode g0;
    public int[] h0;
    public int[] i0;

    public MaterialSwitch(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_Material3_CompoundButton_MaterialSwitch), attributeSet, i2);
        this.V = -1;
        Context context2 = getContext();
        this.T = super.getThumbDrawable();
        this.b0 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.W = super.getTrackDrawable();
        this.e0 = super.getTrackTintList();
        super.setTrackTintList(null);
        jw jwVarM = jna.M(context2, attributeSet, pe8.I, i2, R.style.Widget_Material3_CompoundButton_MaterialSwitch, new int[0]);
        this.U = jwVarM.h(0);
        TypedArray typedArray = (TypedArray) jwVarM.b;
        this.V = typedArray.getDimensionPixelSize(1, -1);
        this.c0 = jwVarM.g(2);
        int i3 = typedArray.getInt(3, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.d0 = f94.D(i3, mode);
        this.a0 = jwVarM.h(4);
        this.f0 = jwVarM.g(5);
        this.g0 = f94.D(typedArray.getInt(6, -1), mode);
        jwVarM.r();
        setEnforceSwitchWidth(false);
        e();
        f();
    }

    public static void g(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        n03.g(drawable, ce1.b(f, colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0)));
    }

    public final void e() {
        this.T = nk.d(this.T, this.b0, getThumbTintMode());
        this.U = nk.d(this.U, this.c0, this.d0);
        h();
        Drawable drawable = this.T;
        Drawable drawable2 = this.U;
        int i2 = this.V;
        super.setThumbDrawable(nk.b(drawable, drawable2, i2, i2));
        refreshDrawableState();
    }

    public final void f() {
        this.W = nk.d(this.W, this.e0, getTrackTintMode());
        this.a0 = nk.d(this.a0, this.f0, this.g0);
        h();
        Drawable layerDrawable = this.W;
        if (layerDrawable != null && this.a0 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.W, this.a0});
        } else if (layerDrawable == null) {
            layerDrawable = this.a0;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public Drawable getThumbDrawable() {
        return this.T;
    }

    @Nullable
    public Drawable getThumbIconDrawable() {
        return this.U;
    }

    public int getThumbIconSize() {
        return this.V;
    }

    @Nullable
    public ColorStateList getThumbIconTintList() {
        return this.c0;
    }

    @NonNull
    public PorterDuff.Mode getThumbIconTintMode() {
        return this.d0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public ColorStateList getThumbTintList() {
        return this.b0;
    }

    @Nullable
    public Drawable getTrackDecorationDrawable() {
        return this.a0;
    }

    @Nullable
    public ColorStateList getTrackDecorationTintList() {
        return this.f0;
    }

    @NonNull
    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.g0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public Drawable getTrackDrawable() {
        return this.W;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public ColorStateList getTrackTintList() {
        return this.e0;
    }

    public final void h() {
        if (this.b0 == null && this.c0 == null && this.e0 == null && this.f0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.b0;
        if (colorStateList != null) {
            g(this.T, colorStateList, this.h0, this.i0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.c0;
        if (colorStateList2 != null) {
            g(this.U, colorStateList2, this.h0, this.i0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.e0;
        if (colorStateList3 != null) {
            g(this.W, colorStateList3, this.h0, this.i0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f0;
        if (colorStateList4 != null) {
            g(this.a0, colorStateList4, this.h0, this.i0, thumbPosition);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        h();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 1);
        if (this.U != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, j0);
        }
        int[] iArr = new int[iArrOnCreateDrawableState.length];
        int i3 = 0;
        for (int i4 : iArrOnCreateDrawableState) {
            if (i4 != 16842912) {
                iArr[i3] = i4;
                i3++;
            }
        }
        this.h0 = iArr;
        this.i0 = nk.g(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(@Nullable Drawable drawable) {
        this.T = drawable;
        e();
    }

    public void setThumbIconDrawable(@Nullable Drawable drawable) {
        this.U = drawable;
        e();
    }

    public void setThumbIconResource(int i2) {
        setThumbIconDrawable(jx6.p(getContext(), i2));
    }

    public void setThumbIconSize(int i2) {
        if (this.V != i2) {
            this.V = i2;
            e();
        }
    }

    public void setThumbIconTintList(@Nullable ColorStateList colorStateList) {
        this.c0 = colorStateList;
        e();
    }

    public void setThumbIconTintMode(@NonNull PorterDuff.Mode mode) {
        this.d0 = mode;
        e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.b0 = colorStateList;
        e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        e();
    }

    public void setTrackDecorationDrawable(@Nullable Drawable drawable) {
        this.a0 = drawable;
        f();
    }

    public void setTrackDecorationResource(int i2) {
        setTrackDecorationDrawable(jx6.p(getContext(), i2));
    }

    public void setTrackDecorationTintList(@Nullable ColorStateList colorStateList) {
        this.f0 = colorStateList;
        f();
    }

    public void setTrackDecorationTintMode(@NonNull PorterDuff.Mode mode) {
        this.g0 = mode;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(@Nullable Drawable drawable) {
        this.W = drawable;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.e0 = colorStateList;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        f();
    }

    public MaterialSwitch(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSwitchStyle);
    }
}
