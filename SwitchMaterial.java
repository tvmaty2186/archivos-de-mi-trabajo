package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import defpackage.d7b;
import defpackage.jna;
import defpackage.lb0;
import defpackage.pe8;
import defpackage.r6b;
import defpackage.v53;
import defpackage.yk7;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class SwitchMaterial extends SwitchCompat {
    public static final int[][] a0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final v53 T;
    public ColorStateList U;
    public ColorStateList V;
    public boolean W;

    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet, i2);
        Context context2 = getContext();
        this.T = new v53(context2);
        jna.e(context2, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        int[] iArr = pe8.c0;
        jna.k(context2, attributeSet, iArr, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        this.W = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.U == null) {
            int iY = lb0.y(com.newleaf.app.android.victor.R.attr.colorSurface, this);
            int iY2 = lb0.y(com.newleaf.app.android.victor.R.attr.colorControlActivated, this);
            float dimension = getResources().getDimension(com.newleaf.app.android.victor.R.dimen.mtrl_switch_thumb_elevation);
            v53 v53Var = this.T;
            if (v53Var.a) {
                float fI = 0.0f;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    WeakHashMap weakHashMap = d7b.a;
                    fI += r6b.i((View) parent);
                }
                dimension += fI;
            }
            int iB = v53Var.b(dimension, iY);
            this.U = new ColorStateList(a0, new int[]{lb0.K(1.0f, iY, iY2), iB, lb0.K(0.38f, iY, iY2), iB});
        }
        return this.U;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.V == null) {
            int iY = lb0.y(com.newleaf.app.android.victor.R.attr.colorSurface, this);
            int iY2 = lb0.y(com.newleaf.app.android.victor.R.attr.colorControlActivated, this);
            int iY3 = lb0.y(com.newleaf.app.android.victor.R.attr.colorOnSurface, this);
            this.V = new ColorStateList(a0, new int[]{lb0.K(0.54f, iY, iY2), lb0.K(0.32f, iY, iY3), lb0.K(0.12f, iY, iY2), lb0.K(0.12f, iY, iY3)});
        }
        return this.V;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.W && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.W && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.W = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.switchStyle);
    }
}
