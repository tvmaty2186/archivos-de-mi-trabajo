package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.j8c;
import defpackage.p09;
import defpackage.r34;
import defpackage.se8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class CardView extends FrameLayout {
    public static final int[] f = {R.attr.colorBackground};
    public boolean a;
    public boolean b;
    public final Rect c;
    public final Rect d;
    public final j8c e;

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i2);
        Rect rect = new Rect();
        this.c = rect;
        this.d = new Rect();
        j8c j8cVar = new j8c();
        j8cVar.b = this;
        this.e = j8cVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, se8.a, i2, com.newleaf.app.android.victor.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.newleaf.app.android.victor.R.color.cardview_light_background) : getResources().getColor(com.newleaf.app.android.victor.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        p09 p09Var = new p09(colorStateListValueOf, dimension);
        j8cVar.a = p09Var;
        setBackgroundDrawable(p09Var);
        setClipToOutline(true);
        setElevation(dimension2);
        r34.M(j8cVar, dimension3);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return ((p09) this.e.a).f3849h;
    }

    public float getCardElevation() {
        return ((CardView) this.e.b).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.c.left;
    }

    public int getContentPaddingRight() {
        return this.c.right;
    }

    public int getContentPaddingTop() {
        return this.c.top;
    }

    public float getMaxCardElevation() {
        return ((p09) this.e.a).e;
    }

    public boolean getPreventCornerOverlap() {
        return this.b;
    }

    public float getRadius() {
        return ((p09) this.e.a).a;
    }

    public boolean getUseCompatPadding() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    public void setCardBackgroundColor(int i2) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
        p09 p09Var = (p09) this.e.a;
        if (colorStateListValueOf == null) {
            p09Var.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        p09Var.f3849h = colorStateListValueOf;
        p09Var.b.setColor(colorStateListValueOf.getColorForState(p09Var.getState(), p09Var.f3849h.getDefaultColor()));
        p09Var.invalidateSelf();
    }

    public void setCardElevation(float f2) {
        ((CardView) this.e.b).setElevation(f2);
    }

    public void setMaxCardElevation(float f2) {
        r34.M(this.e, f2);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i2) {
        super.setMinimumHeight(i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i2) {
        super.setMinimumWidth(i2);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.b) {
            this.b = z;
            j8c j8cVar = this.e;
            r34.M(j8cVar, ((p09) j8cVar.a).e);
        }
    }

    public void setRadius(float f2) {
        p09 p09Var = (p09) this.e.a;
        if (f2 == p09Var.a) {
            return;
        }
        p09Var.a = f2;
        p09Var.b(null);
        p09Var.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.a != z) {
            this.a = z;
            j8c j8cVar = this.e;
            r34.M(j8cVar, ((p09) j8cVar.a).e);
        }
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        p09 p09Var = (p09) this.e.a;
        if (colorStateList == null) {
            p09Var.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        p09Var.f3849h = colorStateList;
        p09Var.b.setColor(colorStateList.getColorForState(p09Var.getState(), p09Var.f3849h.getDefaultColor()));
        p09Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i2, int i3, int i4, int i5) {
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.cardViewStyle);
    }

    public CardView(Context context) {
        this(context, null);
    }
}
