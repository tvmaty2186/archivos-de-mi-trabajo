package com.flyco.tablayout;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import defpackage.af7;
import defpackage.g5;
import defpackage.j2b;
import defpackage.jcb;
import defpackage.ke8;
import defpackage.y02;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class SlidingTabLayout extends HorizontalScrollView implements jcb {
    public boolean A;
    public int B;
    public float C;
    public int D;
    public int E;
    public float F;
    public float G;
    public float H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public boolean N;
    public float O;
    public final Paint P;
    public af7 Q;
    public final Context a;
    public ViewPager b;
    public final LinearLayout c;
    public int d;
    public float e;
    public int f;
    public final Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GradientDrawable f964i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Path m;
    public int n;
    public float o;
    public boolean p;
    public float q;
    public int r;
    public float s;
    public float t;
    public float u;
    public final float v;
    public final float w;
    public final float x;
    public final float y;
    public int z;

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i2) {
        float f;
        super(context, attributeSet, i2);
        this.g = new Rect();
        this.f963h = new Rect();
        this.f964i = new GradientDrawable();
        this.j = new Paint(1);
        this.k = new Paint(1);
        this.l = new Paint(1);
        this.m = new Path();
        this.n = 0;
        this.P = new Paint(1);
        new SparseArray();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        addView(linearLayout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ke8.d);
        int i3 = typedArrayObtainStyledAttributes.getInt(11, 0);
        this.n = i3;
        this.r = typedArrayObtainStyledAttributes.getColor(3, Color.parseColor(i3 == 2 ? "#4B6A87" : "#ffffff"));
        int i4 = this.n;
        if (i4 == 1) {
            f = 4.0f;
        } else {
            f = i4 == 2 ? -1 : 2;
        }
        this.s = typedArrayObtainStyledAttributes.getDimension(6, b(f));
        this.t = typedArrayObtainStyledAttributes.getDimension(12, b(this.n == 1 ? 10.0f : -1.0f));
        this.u = typedArrayObtainStyledAttributes.getDimension(4, b(this.n == 2 ? -1.0f : 0.0f));
        this.v = typedArrayObtainStyledAttributes.getDimension(8, b(0.0f));
        this.w = typedArrayObtainStyledAttributes.getDimension(10, b(this.n == 2 ? 7.0f : 0.0f));
        this.x = typedArrayObtainStyledAttributes.getDimension(9, b(0.0f));
        this.y = typedArrayObtainStyledAttributes.getDimension(7, b(this.n != 2 ? 0.0f : 7.0f));
        this.z = typedArrayObtainStyledAttributes.getInt(5, 80);
        this.A = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.B = typedArrayObtainStyledAttributes.getColor(22, Color.parseColor("#ffffff"));
        this.C = typedArrayObtainStyledAttributes.getDimension(24, b(0.0f));
        this.D = typedArrayObtainStyledAttributes.getInt(23, 80);
        this.E = typedArrayObtainStyledAttributes.getColor(0, Color.parseColor("#ffffff"));
        this.F = typedArrayObtainStyledAttributes.getDimension(2, b(0.0f));
        this.G = typedArrayObtainStyledAttributes.getDimension(1, b(12.0f));
        this.H = typedArrayObtainStyledAttributes.getDimension(21, (int) ((14.0f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
        this.I = typedArrayObtainStyledAttributes.getColor(19, Color.parseColor("#ffffff"));
        this.J = typedArrayObtainStyledAttributes.getColor(20, Color.parseColor("#AAffffff"));
        this.K = typedArrayObtainStyledAttributes.getInt(18, 0);
        this.L = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.p = typedArrayObtainStyledAttributes.getBoolean(15, false);
        float dimension = typedArrayObtainStyledAttributes.getDimension(16, b(-1.0f));
        this.q = dimension;
        this.o = typedArrayObtainStyledAttributes.getDimension(14, (this.p || dimension > 0.0f) ? b(0.0f) : b(20.0f));
        typedArrayObtainStyledAttributes.recycle();
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (attributeValue.equals("-1") || attributeValue.equals("-2")) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_height});
        typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -2);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        int i2 = this.d;
        LinearLayout linearLayout = this.c;
        View childAt = linearLayout.getChildAt(i2);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        int i3 = this.n;
        Paint paint = this.P;
        if (i3 == 0 && this.A) {
            TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            paint.setTextSize(this.H);
            this.O = ((right - left) - paint.measureText(textView.getText().toString())) / 2.0f;
        }
        int i4 = this.d;
        if (i4 < this.f - 1) {
            View childAt2 = linearLayout.getChildAt(i4 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.e;
            left = y02.a(left2, left, f, left);
            right = y02.a(right2, right, f, right);
            if (this.n == 0 && this.A) {
                TextView textView2 = (TextView) childAt2.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
                paint.setTextSize(this.H);
                float fMeasureText = ((right2 - left2) - paint.measureText(textView2.getText().toString())) / 2.0f;
                float f2 = this.O;
                this.O = y02.a(fMeasureText, f2, this.e, f2);
            }
        }
        int i5 = (int) left;
        Rect rect = this.g;
        rect.left = i5;
        int i6 = (int) right;
        rect.right = i6;
        if (this.n == 0 && this.A) {
            float f3 = this.O;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.f963h;
        rect2.left = i5;
        rect2.right = i6;
        if (this.t < 0.0f) {
            return;
        }
        float width = ((childAt.getWidth() - this.t) / 2.0f) + childAt.getLeft();
        int i7 = this.d;
        if (i7 < this.f - 1) {
            width += this.e * ((linearLayout.getChildAt(i7 + 1).getWidth() / 2) + (childAt.getWidth() / 2));
        }
        int i8 = (int) width;
        rect.left = i8;
        rect.right = (int) (i8 + this.t);
    }

    public final int b(float f) {
        return (int) ((f * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void c() {
        if (this.f <= 0) {
            return;
        }
        float f = this.e;
        int i2 = this.d;
        LinearLayout linearLayout = this.c;
        int width = (int) (f * linearLayout.getChildAt(i2).getWidth());
        int left = linearLayout.getChildAt(this.d).getLeft() + width;
        if (this.d > 0 || width > 0) {
            int width2 = left - ((getWidth() / 2) - getPaddingLeft());
            a();
            Rect rect = this.f963h;
            left = width2 + ((rect.right - rect.left) / 2);
        }
        if (left != this.M) {
            this.M = left;
            scrollTo(left, 0);
        }
    }

    public final void d(int i2) {
        int i3 = 0;
        while (i3 < this.f) {
            View childAt = this.c.getChildAt(i3);
            boolean z = i3 == i2;
            TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(z ? this.I : this.J);
                if (this.K == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i3++;
        }
    }

    public final void e() {
        int i2 = 0;
        while (i2 < this.f) {
            TextView textView = (TextView) this.c.getChildAt(i2).findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(i2 == this.d ? this.I : this.J);
                textView.setTextSize(0, this.H);
                float f = this.o;
                textView.setPadding((int) f, 0, (int) f, 0);
                if (this.L) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i3 = this.K;
                if (i3 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i3 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i2++;
        }
    }

    public int getCurrentTab() {
        return this.d;
    }

    public int getDividerColor() {
        return this.E;
    }

    public float getDividerPadding() {
        return this.G;
    }

    public float getDividerWidth() {
        return this.F;
    }

    public int getIndicatorColor() {
        return this.r;
    }

    public float getIndicatorCornerRadius() {
        return this.u;
    }

    public float getIndicatorHeight() {
        return this.s;
    }

    public float getIndicatorMarginBottom() {
        return this.y;
    }

    public float getIndicatorMarginLeft() {
        return this.v;
    }

    public float getIndicatorMarginRight() {
        return this.x;
    }

    public float getIndicatorMarginTop() {
        return this.w;
    }

    public int getIndicatorStyle() {
        return this.n;
    }

    public float getIndicatorWidth() {
        return this.t;
    }

    public int getTabCount() {
        return this.f;
    }

    public float getTabPadding() {
        return this.o;
    }

    public float getTabWidth() {
        return this.q;
    }

    public int getTextBold() {
        return this.K;
    }

    public int getTextSelectColor() {
        return this.I;
    }

    public int getTextUnselectColor() {
        return this.J;
    }

    public float getTextsize() {
        return this.H;
    }

    public int getUnderlineColor() {
        return this.B;
    }

    public float getUnderlineHeight() {
        return this.C;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f = this.F;
        LinearLayout linearLayout = this.c;
        if (f > 0.0f) {
            Paint paint = this.k;
            paint.setStrokeWidth(f);
            paint.setColor(this.E);
            for (int i2 = 0; i2 < this.f - 1; i2++) {
                View childAt = linearLayout.getChildAt(i2);
                canvas.drawLine(childAt.getRight() + paddingLeft, this.G, childAt.getRight() + paddingLeft, height - this.G, paint);
            }
        }
        if (this.C > 0.0f) {
            int i3 = this.B;
            Paint paint2 = this.j;
            paint2.setColor(i3);
            if (this.D == 80) {
                float f2 = height;
                canvas.drawRect(paddingLeft, f2 - this.C, linearLayout.getWidth() + paddingLeft, f2, paint2);
            } else {
                canvas.drawRect(paddingLeft, 0.0f, linearLayout.getWidth() + paddingLeft, this.C, paint2);
            }
        }
        a();
        int i4 = this.n;
        Rect rect = this.g;
        if (i4 == 1) {
            if (this.s > 0.0f) {
                int i5 = this.r;
                Paint paint3 = this.l;
                paint3.setColor(i5);
                Path path = this.m;
                path.reset();
                float f3 = height;
                path.moveTo(rect.left + paddingLeft, f3);
                path.lineTo((rect.right / 2) + (rect.left / 2) + paddingLeft, f3 - this.s);
                path.lineTo(paddingLeft + rect.right, f3);
                path.close();
                canvas.drawPath(path, paint3);
                return;
            }
            return;
        }
        float f4 = this.s;
        float f5 = this.y;
        float f6 = this.x;
        float f7 = this.v;
        float f8 = this.w;
        GradientDrawable gradientDrawable = this.f964i;
        if (i4 != 2) {
            if (f4 > 0.0f) {
                gradientDrawable.setColor(this.r);
                if (this.z == 80) {
                    gradientDrawable.setBounds(((int) f7) + paddingLeft + rect.left, (height - ((int) this.s)) - ((int) f5), (paddingLeft + rect.right) - ((int) f6), height - ((int) f5));
                } else {
                    gradientDrawable.setBounds(((int) f7) + paddingLeft + rect.left, (int) f8, (paddingLeft + rect.right) - ((int) f6), ((int) this.s) + ((int) f8));
                }
                gradientDrawable.setCornerRadius(this.u);
                gradientDrawable.draw(canvas);
                return;
            }
            return;
        }
        if (f4 < 0.0f) {
            this.s = (height - f8) - f5;
        }
        float f9 = this.s;
        if (f9 > 0.0f) {
            float f10 = this.u;
            if (f10 < 0.0f || f10 > f9 / 2.0f) {
                this.u = f9 / 2.0f;
            }
            gradientDrawable.setColor(this.r);
            gradientDrawable.setBounds(((int) f7) + paddingLeft + rect.left, (int) f8, (int) ((paddingLeft + rect.right) - f6), (int) (f8 + this.s));
            gradientDrawable.setCornerRadius(this.u);
            gradientDrawable.draw(canvas);
        }
    }

    @Override // defpackage.jcb
    public final void onPageScrolled(int i2, float f, int i3) {
        this.d = i2;
        this.e = f;
        c();
        invalidate();
    }

    @Override // defpackage.jcb
    public final void onPageSelected(int i2) {
        d(i2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.d != 0 && this.c.getChildCount() > 0) {
                d(this.d);
                c();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.d);
        return bundle;
    }

    public void setCurrentTab(int i2) {
        this.d = i2;
        this.b.setCurrentItem(i2);
    }

    public void setDividerColor(int i2) {
        this.E = i2;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.G = b(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.F = b(f);
        invalidate();
    }

    public void setIndicatorColor(int i2) {
        this.r = i2;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.u = b(f);
        invalidate();
    }

    public void setIndicatorGravity(int i2) {
        this.z = i2;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.s = b(f);
        invalidate();
    }

    public void setIndicatorStyle(int i2) {
        this.n = i2;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.t = b(f);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.A = z;
        invalidate();
    }

    public void setOnTabSelectListener(af7 af7Var) {
        this.Q = af7Var;
    }

    public void setSnapOnTabClick(boolean z) {
        this.N = z;
    }

    public void setTabPadding(float f) {
        this.o = b(f);
        e();
    }

    public void setTabSpaceEqual(boolean z) {
        this.p = z;
        e();
    }

    public void setTabWidth(float f) {
        this.q = b(f);
        e();
    }

    public void setTextAllCaps(boolean z) {
        this.L = z;
        e();
    }

    public void setTextBold(int i2) {
        this.K = i2;
        e();
    }

    public void setTextSelectColor(int i2) {
        this.I = i2;
        e();
    }

    public void setTextUnselectColor(int i2) {
        this.J = i2;
        e();
    }

    public void setTextsize(float f) {
        this.H = (int) ((f * this.a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
        e();
    }

    public void setUnderlineColor(int i2) {
        this.B = i2;
        invalidate();
    }

    public void setUnderlineGravity(int i2) {
        this.D = i2;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.C = b(f);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            j2b.h("ViewPager or ViewPager adapter can not be NULL !");
            return;
        }
        this.b = viewPager;
        viewPager.removeOnPageChangeListener(this);
        this.b.addOnPageChangeListener(this);
        LinearLayout linearLayout = this.c;
        linearLayout.removeAllViews();
        this.f = this.b.getAdapter().getCount();
        for (int i2 = 0; i2 < this.f; i2++) {
            View viewInflate = View.inflate(this.a, com.newleaf.app.android.victor.R.layout.layout_tab, null);
            String string = this.b.getAdapter().getPageTitle(i2).toString();
            TextView textView = (TextView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            if (textView != null && string != null) {
                textView.setText(string);
            }
            viewInflate.setOnClickListener(new g5(this, 11));
            LinearLayout.LayoutParams layoutParams = this.p ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
            if (this.q > 0.0f) {
                layoutParams = new LinearLayout.LayoutParams((int) this.q, -1);
            }
            linearLayout.addView(viewInflate, i2, layoutParams);
        }
        e();
    }

    @Override // defpackage.jcb
    public final void onPageScrollStateChanged(int i2) {
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
