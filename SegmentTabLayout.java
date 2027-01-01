package com.flyco.tablayout;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.af7;
import defpackage.g5;
import defpackage.j2b;
import defpackage.ke8;
import defpackage.ma9;
import defpackage.ux;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class SegmentTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {
    public float A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public final int F;
    public final int G;
    public final float H;
    public final ValueAnimator I;
    public final OvershootInterpolator J;
    public final float[] K;
    public boolean L;
    public af7 M;
    public final ma9 N;
    public final ma9 O;
    public final Context a;
    public String[] b;
    public final LinearLayout c;
    public int d;
    public int e;
    public int f;
    public final Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GradientDrawable f961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GradientDrawable f962i;
    public final Paint j;
    public float k;
    public boolean l;
    public float m;
    public int n;
    public float o;
    public float p;
    public final float q;
    public final float r;
    public final float s;
    public final float t;
    public long u;
    public boolean v;
    public boolean w;
    public int x;
    public float y;
    public float z;

    public SegmentTabLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.g = new Rect();
        this.f961h = new GradientDrawable();
        this.f962i = new GradientDrawable();
        this.j = new Paint(1);
        this.J = new OvershootInterpolator(0.8f);
        this.K = new float[8];
        this.L = true;
        new Paint(1);
        new SparseArray();
        ma9 ma9Var = new ma9();
        this.N = ma9Var;
        ma9 ma9Var2 = new ma9();
        this.O = ma9Var2;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        addView(linearLayout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ke8.c);
        this.n = typedArrayObtainStyledAttributes.getColor(9, Color.parseColor("#222831"));
        this.o = typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        this.p = typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float f = 0.0f;
        this.q = typedArrayObtainStyledAttributes.getDimension(13, b(0.0f));
        this.r = typedArrayObtainStyledAttributes.getDimension(15, 0.0f);
        this.s = typedArrayObtainStyledAttributes.getDimension(14, b(0.0f));
        this.t = typedArrayObtainStyledAttributes.getDimension(12, 0.0f);
        this.v = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.w = typedArrayObtainStyledAttributes.getBoolean(8, true);
        this.u = typedArrayObtainStyledAttributes.getInt(6, -1);
        this.x = typedArrayObtainStyledAttributes.getColor(3, this.n);
        this.y = typedArrayObtainStyledAttributes.getDimension(5, b(1.0f));
        this.z = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.A = typedArrayObtainStyledAttributes.getDimension(23, (int) ((13.0f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
        this.B = typedArrayObtainStyledAttributes.getColor(21, Color.parseColor("#ffffff"));
        this.C = typedArrayObtainStyledAttributes.getColor(22, this.n);
        this.D = typedArrayObtainStyledAttributes.getInt(20, 0);
        this.E = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.l = typedArrayObtainStyledAttributes.getBoolean(17, true);
        float dimension = typedArrayObtainStyledAttributes.getDimension(18, b(-1.0f));
        this.m = dimension;
        if (!this.l && dimension <= 0.0f) {
            f = 10.0f;
        }
        this.k = typedArrayObtainStyledAttributes.getDimension(16, b(f));
        this.F = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.G = typedArrayObtainStyledAttributes.getColor(1, this.n);
        this.H = typedArrayObtainStyledAttributes.getDimension(2, b(1.0f));
        typedArrayObtainStyledAttributes.recycle();
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_height});
            typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ux(5), ma9Var2, ma9Var);
        this.I = valueAnimatorOfObject;
        valueAnimatorOfObject.addUpdateListener(this);
    }

    public final void a() {
        View childAt = this.c.getChildAt(this.d);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        Rect rect = this.g;
        rect.left = (int) left;
        rect.right = (int) right;
        boolean z = this.v;
        float[] fArr = this.K;
        if (z) {
            float f = this.p;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
            return;
        }
        int i2 = this.d;
        if (i2 == 0) {
            float f2 = this.p;
            fArr[0] = f2;
            fArr[1] = f2;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f2;
            fArr[7] = f2;
            return;
        }
        if (i2 != this.f - 1) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            return;
        }
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f3 = this.p;
        fArr[2] = f3;
        fArr[3] = f3;
        fArr[4] = f3;
        fArr[5] = f3;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
    }

    public final int b(float f) {
        return (int) ((f * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void c(int i2) {
        int i3 = 0;
        while (i3 < this.f) {
            View childAt = this.c.getChildAt(i3);
            boolean z = i3 == i2;
            TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            textView.setTextColor(z ? this.B : this.C);
            if (this.D == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i3++;
        }
    }

    public final void d() {
        int i2 = 0;
        while (i2 < this.f) {
            View childAt = this.c.getChildAt(i2);
            float f = this.k;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            textView.setTextColor(i2 == this.d ? this.B : this.C);
            textView.setTextSize(0, this.A);
            if (this.E) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i3 = this.D;
            if (i3 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i3 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            i2++;
        }
    }

    public int getCurrentTab() {
        return this.d;
    }

    public int getDividerColor() {
        return this.x;
    }

    public float getDividerPadding() {
        return this.z;
    }

    public float getDividerWidth() {
        return this.y;
    }

    public long getIndicatorAnimDuration() {
        return this.u;
    }

    public int getIndicatorColor() {
        return this.n;
    }

    public float getIndicatorCornerRadius() {
        return this.p;
    }

    public float getIndicatorHeight() {
        return this.o;
    }

    public float getIndicatorMarginBottom() {
        return this.t;
    }

    public float getIndicatorMarginLeft() {
        return this.q;
    }

    public float getIndicatorMarginRight() {
        return this.s;
    }

    public float getIndicatorMarginTop() {
        return this.r;
    }

    public int getTabCount() {
        return this.f;
    }

    public float getTabPadding() {
        return this.k;
    }

    public float getTabWidth() {
        return this.m;
    }

    public int getTextBold() {
        return this.D;
    }

    public int getTextSelectColor() {
        return this.B;
    }

    public int getTextUnselectColor() {
        return this.C;
    }

    public float getTextsize() {
        return this.A;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ma9 ma9Var = (ma9) valueAnimator.getAnimatedValue();
        int i2 = (int) ma9Var.a;
        Rect rect = this.g;
        rect.left = i2;
        rect.right = (int) ma9Var.b;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f = this.o;
        float f2 = this.r;
        if (f < 0.0f) {
            this.o = (height - f2) - this.t;
        }
        float f3 = this.p;
        if (f3 < 0.0f || f3 > this.o / 2.0f) {
            this.p = this.o / 2.0f;
        }
        int i2 = this.F;
        GradientDrawable gradientDrawable = this.f962i;
        gradientDrawable.setColor(i2);
        gradientDrawable.setStroke((int) this.H, this.G);
        gradientDrawable.setCornerRadius(this.p);
        gradientDrawable.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        gradientDrawable.draw(canvas);
        if (!this.v) {
            float f4 = this.y;
            if (f4 > 0.0f) {
                Paint paint = this.j;
                paint.setStrokeWidth(f4);
                paint.setColor(this.x);
                for (int i3 = 0; i3 < this.f - 1; i3++) {
                    View childAt = this.c.getChildAt(i3);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.z, childAt.getRight() + paddingLeft, height - this.z, paint);
                }
            }
        }
        if (!this.v) {
            a();
        } else if (this.L) {
            this.L = false;
            a();
        }
        int i4 = this.n;
        GradientDrawable gradientDrawable2 = this.f961h;
        gradientDrawable2.setColor(i4);
        int i5 = ((int) this.q) + paddingLeft;
        Rect rect = this.g;
        gradientDrawable2.setBounds(i5 + rect.left, (int) f2, (int) ((paddingLeft + rect.right) - this.s), (int) (f2 + this.o));
        gradientDrawable2.setCornerRadii(this.K);
        gradientDrawable2.draw(canvas);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.d != 0 && this.c.getChildCount() > 0) {
                c(this.d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.d);
        return bundle;
    }

    public void setCurrentTab(int i2) {
        this.e = this.d;
        this.d = i2;
        c(i2);
        if (!this.v) {
            invalidate();
            return;
        }
        int i3 = this.d;
        LinearLayout linearLayout = this.c;
        View childAt = linearLayout.getChildAt(i3);
        float left = childAt.getLeft();
        ma9 ma9Var = this.N;
        ma9Var.a = left;
        ma9Var.b = childAt.getRight();
        View childAt2 = linearLayout.getChildAt(this.e);
        float left2 = childAt2.getLeft();
        ma9 ma9Var2 = this.O;
        ma9Var2.a = left2;
        float right = childAt2.getRight();
        ma9Var2.b = right;
        if (ma9Var2.a == ma9Var.a && right == ma9Var.b) {
            invalidate();
            return;
        }
        ValueAnimator valueAnimator = this.I;
        valueAnimator.setObjectValues(ma9Var2, ma9Var);
        if (this.w) {
            valueAnimator.setInterpolator(this.J);
        }
        if (this.u < 0) {
            this.u = this.w ? 500L : 250L;
        }
        valueAnimator.setDuration(this.u);
        valueAnimator.start();
    }

    public void setDividerColor(int i2) {
        this.x = i2;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.z = b(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.y = b(f);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.u = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.v = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.w = z;
    }

    public void setIndicatorColor(int i2) {
        this.n = i2;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.p = b(f);
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.o = b(f);
        invalidate();
    }

    public void setOnTabSelectListener(af7 af7Var) {
        this.M = af7Var;
    }

    public void setTabData(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            j2b.h("Titles can not be NULL or EMPTY !");
            return;
        }
        this.b = strArr;
        LinearLayout linearLayout = this.c;
        linearLayout.removeAllViews();
        this.f = this.b.length;
        for (int i2 = 0; i2 < this.f; i2++) {
            View viewInflate = View.inflate(this.a, com.newleaf.app.android.victor.R.layout.layout_tab_segment, null);
            viewInflate.setTag(Integer.valueOf(i2));
            ((TextView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title)).setText(this.b[i2]);
            viewInflate.setOnClickListener(new g5(this, 9));
            LinearLayout.LayoutParams layoutParams = this.l ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
            if (this.m > 0.0f) {
                layoutParams = new LinearLayout.LayoutParams((int) this.m, -1);
            }
            linearLayout.addView(viewInflate, i2, layoutParams);
        }
        d();
    }

    public void setTabPadding(float f) {
        this.k = b(f);
        d();
    }

    public void setTabSpaceEqual(boolean z) {
        this.l = z;
        d();
    }

    public void setTabWidth(float f) {
        this.m = b(f);
        d();
    }

    public void setTextAllCaps(boolean z) {
        this.E = z;
        d();
    }

    public void setTextBold(int i2) {
        this.D = i2;
        d();
    }

    public void setTextSelectColor(int i2) {
        this.B = i2;
        d();
    }

    public void setTextUnselectColor(int i2) {
        this.C = i2;
        d();
    }

    public void setTextsize(float f) {
        this.A = (int) ((f * this.a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
        d();
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
