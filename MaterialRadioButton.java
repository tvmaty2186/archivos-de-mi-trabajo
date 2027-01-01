package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import defpackage.dm1;
import defpackage.jna;
import defpackage.jr0;
import defpackage.lb0;
import defpackage.pe8;
import defpackage.yk7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MaterialRadioButton extends AppCompatRadioButton {
    public static final int[][] g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList e;
    public boolean f;

    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, i2);
        Context context2 = getContext();
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.G, i2, com.newleaf.app.android.victor.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayL.hasValue(0)) {
            dm1.c(this, jr0.n(context2, typedArrayL, 0));
        }
        this.f = typedArrayL.getBoolean(1, false);
        typedArrayL.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.e == null) {
            int iY = lb0.y(com.newleaf.app.android.victor.R.attr.colorControlActivated, this);
            int iY2 = lb0.y(com.newleaf.app.android.victor.R.attr.colorOnSurface, this);
            int iY3 = lb0.y(com.newleaf.app.android.victor.R.attr.colorSurface, this);
            this.e = new ColorStateList(g, new int[]{lb0.K(1.0f, iY3, iY), lb0.K(0.54f, iY3, iY2), lb0.K(0.38f, iY3, iY2), lb0.K(0.38f, iY3, iY2)});
        }
        return this.e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f && dm1.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f = z;
        if (z) {
            dm1.c(this, getMaterialThemeColorsTintList());
        } else {
            dm1.c(this, null);
        }
    }

    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.radioButtonStyle);
    }
}
