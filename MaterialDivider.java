package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.d7b;
import defpackage.g96;
import defpackage.jna;
import defpackage.jr0;
import defpackage.pe8;
import defpackage.pq1;
import defpackage.yk7;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class MaterialDivider extends View {
    public final g96 a;
    public int b;
    public int c;
    public int d;
    public int e;

    public MaterialDivider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(yk7.k0(context, attributeSet, i2, R.style.Widget_MaterialComponents_MaterialDivider), attributeSet, i2);
        Context context2 = getContext();
        this.a = new g96();
        TypedArray typedArrayL = jna.L(context2, attributeSet, pe8.F, i2, R.style.Widget_MaterialComponents_MaterialDivider, new int[0]);
        this.b = typedArrayL.getDimensionPixelSize(3, getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.d = typedArrayL.getDimensionPixelOffset(2, 0);
        this.e = typedArrayL.getDimensionPixelOffset(1, 0);
        setDividerColor(jr0.n(context2, typedArrayL, 0).getDefaultColor());
        typedArrayL.recycle();
    }

    public int getDividerColor() {
        return this.c;
    }

    public int getDividerInsetEnd() {
        return this.e;
    }

    public int getDividerInsetStart() {
        return this.d;
    }

    public int getDividerThickness() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int i2;
        super.onDraw(canvas);
        WeakHashMap weakHashMap = d7b.a;
        boolean z = getLayoutDirection() == 1;
        int i3 = z ? this.e : this.d;
        if (z) {
            width = getWidth();
            i2 = this.d;
        } else {
            width = getWidth();
            i2 = this.e;
        }
        int i4 = width - i2;
        int bottom = getBottom() - getTop();
        g96 g96Var = this.a;
        g96Var.setBounds(i3, 0, i4, bottom);
        g96Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int mode = View.MeasureSpec.getMode(i3);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i4 = this.b;
            if (i4 > 0 && measuredHeight != i4) {
                measuredHeight = i4;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i2) {
        if (this.c != i2) {
            this.c = i2;
            this.a.n(ColorStateList.valueOf(i2));
            invalidate();
        }
    }

    public void setDividerColorResource(int i2) {
        setDividerColor(pq1.getColor(getContext(), i2));
    }

    public void setDividerInsetEnd(int i2) {
        this.e = i2;
    }

    public void setDividerInsetEndResource(int i2) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i2));
    }

    public void setDividerInsetStart(int i2) {
        this.d = i2;
    }

    public void setDividerInsetStartResource(int i2) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i2));
    }

    public void setDividerThickness(int i2) {
        if (this.b != i2) {
            this.b = i2;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i2) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i2));
    }

    public MaterialDivider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialDividerStyle);
    }
}
