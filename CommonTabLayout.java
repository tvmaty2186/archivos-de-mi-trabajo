package com.flyco.tablayout;

import android.R;
import android.animation.ValueAnimator;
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
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.af7;
import defpackage.dv9;
import defpackage.hi1;
import defpackage.j2b;
import defpackage.ke8;
import defpackage.ux;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class CommonTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {
    public boolean A;
    public int B;
    public int C;
    public float D;
    public int E;
    public int F;
    public float G;
    public float H;
    public float I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public int O;
    public float P;
    public float Q;
    public float R;
    public final ValueAnimator S;
    public final OvershootInterpolator T;
    public boolean U;
    public final hi1 V;
    public final hi1 W;
    public final Context a;
    public final ArrayList b;
    public final LinearLayout c;
    public int d;
    public int e;
    public int f;
    public final Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GradientDrawable f959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f960i;
    public final Paint j;
    public final Paint k;
    public final Path l;
    public int m;
    public float n;
    public boolean o;
    public float p;
    public int q;
    public float r;
    public float s;
    public float t;
    public final float u;
    public final float v;
    public final float w;
    public final float x;
    public long y;
    public boolean z;

    public CommonTabLayout(Context context, AttributeSet attributeSet, int i2) {
        float f;
        super(context, attributeSet, i2);
        this.b = new ArrayList();
        this.g = new Rect();
        this.f959h = new GradientDrawable();
        this.f960i = new Paint(1);
        this.j = new Paint(1);
        this.k = new Paint(1);
        this.l = new Path();
        this.m = 0;
        this.T = new OvershootInterpolator(1.5f);
        this.U = true;
        new Paint(1);
        new SparseArray();
        hi1 hi1Var = new hi1();
        this.V = hi1Var;
        hi1 hi1Var2 = new hi1();
        this.W = hi1Var2;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        addView(linearLayout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ke8.a);
        int i3 = typedArrayObtainStyledAttributes.getInt(19, 0);
        this.m = i3;
        this.q = typedArrayObtainStyledAttributes.getColor(11, Color.parseColor(i3 == 2 ? "#4B6A87" : "#ffffff"));
        int i4 = this.m;
        if (i4 == 1) {
            f = 4.0f;
        } else {
            f = i4 == 2 ? -1 : 2;
        }
        this.r = typedArrayObtainStyledAttributes.getDimension(14, b(f));
        this.s = typedArrayObtainStyledAttributes.getDimension(20, b(this.m == 1 ? 10.0f : -1.0f));
        this.t = typedArrayObtainStyledAttributes.getDimension(12, b(this.m == 2 ? -1.0f : 0.0f));
        this.u = typedArrayObtainStyledAttributes.getDimension(16, b(0.0f));
        this.v = typedArrayObtainStyledAttributes.getDimension(18, b(this.m == 2 ? 7.0f : 0.0f));
        this.w = typedArrayObtainStyledAttributes.getDimension(17, b(0.0f));
        this.x = typedArrayObtainStyledAttributes.getDimension(15, b(this.m == 2 ? 7.0f : 0.0f));
        this.z = typedArrayObtainStyledAttributes.getBoolean(9, true);
        this.A = typedArrayObtainStyledAttributes.getBoolean(10, true);
        this.y = typedArrayObtainStyledAttributes.getInt(8, -1);
        this.B = typedArrayObtainStyledAttributes.getInt(13, 80);
        this.C = typedArrayObtainStyledAttributes.getColor(29, Color.parseColor("#ffffff"));
        this.D = typedArrayObtainStyledAttributes.getDimension(31, b(0.0f));
        this.E = typedArrayObtainStyledAttributes.getInt(30, 80);
        this.F = typedArrayObtainStyledAttributes.getColor(0, Color.parseColor("#ffffff"));
        this.G = typedArrayObtainStyledAttributes.getDimension(2, b(0.0f));
        this.H = typedArrayObtainStyledAttributes.getDimension(1, b(12.0f));
        this.I = typedArrayObtainStyledAttributes.getDimension(28, (int) ((13.0f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
        this.J = typedArrayObtainStyledAttributes.getColor(26, Color.parseColor("#ffffff"));
        this.K = typedArrayObtainStyledAttributes.getColor(27, Color.parseColor("#AAffffff"));
        this.L = typedArrayObtainStyledAttributes.getInt(25, 0);
        this.M = typedArrayObtainStyledAttributes.getBoolean(24, false);
        this.N = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.O = typedArrayObtainStyledAttributes.getInt(3, 48);
        this.P = typedArrayObtainStyledAttributes.getDimension(7, b(0.0f));
        this.Q = typedArrayObtainStyledAttributes.getDimension(4, b(0.0f));
        this.R = typedArrayObtainStyledAttributes.getDimension(5, b(2.5f));
        this.o = typedArrayObtainStyledAttributes.getBoolean(22, true);
        float dimension = typedArrayObtainStyledAttributes.getDimension(23, b(-1.0f));
        this.p = dimension;
        this.n = typedArrayObtainStyledAttributes.getDimension(21, (this.o || dimension > 0.0f) ? b(0.0f) : b(10.0f));
        typedArrayObtainStyledAttributes.recycle();
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_height});
            typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ux(2), hi1Var2, hi1Var);
        this.S = valueAnimatorOfObject;
        valueAnimatorOfObject.addUpdateListener(this);
    }

    public final void a() {
        View childAt = this.c.getChildAt(this.d);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        Rect rect = this.g;
        rect.left = (int) left;
        rect.right = (int) right;
        if (this.s < 0.0f) {
            return;
        }
        float left2 = childAt.getLeft();
        float width = childAt.getWidth();
        float f = this.s;
        int i2 = (int) (((width - f) / 2.0f) + left2);
        rect.left = i2;
        rect.right = (int) (i2 + f);
    }

    public final int b(float f) {
        return (int) ((f * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void c() {
        View viewInflate;
        this.c.removeAllViews();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        this.f = size;
        if (size <= 0) {
            e();
            return;
        }
        int i2 = this.O;
        Context context = this.a;
        if (i2 == 3) {
            viewInflate = View.inflate(context, com.newleaf.app.android.victor.R.layout.layout_tab_left, null);
        } else if (i2 != 5) {
            viewInflate = i2 == 80 ? View.inflate(context, com.newleaf.app.android.victor.R.layout.layout_tab_bottom, null) : View.inflate(context, com.newleaf.app.android.victor.R.layout.layout_tab_top, null);
        } else {
            viewInflate = View.inflate(context, com.newleaf.app.android.victor.R.layout.layout_tab_right, null);
        }
        viewInflate.setTag(0);
        throw dv9.d(0, arrayList);
    }

    public final void d(int i2) {
        if (this.f > 0) {
            View childAt = this.c.getChildAt(0);
            ((TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title)).setTextColor(i2 == 0 ? this.J : this.K);
            if (this.b.get(0) == null) {
                throw null;
            }
            j2b.c();
        }
    }

    public final void e() {
        int i2 = 0;
        while (i2 < this.f) {
            View childAt = this.c.getChildAt(i2);
            int i3 = (int) this.n;
            childAt.setPadding(i3, 0, i3, 0);
            TextView textView = (TextView) childAt.findViewById(com.newleaf.app.android.victor.R.id.tv_tab_title);
            textView.setTextColor(i2 == this.d ? this.J : this.K);
            textView.setTextSize(0, this.I);
            if (this.M) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i4 = this.L;
            if (i4 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i4 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            ImageView imageView = (ImageView) childAt.findViewById(com.newleaf.app.android.victor.R.id.iv_tab_icon);
            if (this.N) {
                imageView.setVisibility(0);
                if (this.b.get(i2) == null) {
                    int i5 = this.d;
                    throw null;
                }
                j2b.c();
                return;
            }
            imageView.setVisibility(8);
            i2++;
        }
    }

    public int getCurrentTab() {
        return this.d;
    }

    public int getDividerColor() {
        return this.F;
    }

    public float getDividerPadding() {
        return this.H;
    }

    public float getDividerWidth() {
        return this.G;
    }

    public int getIconGravity() {
        return this.O;
    }

    public float getIconHeight() {
        return this.Q;
    }

    public float getIconMargin() {
        return this.R;
    }

    public float getIconWidth() {
        return this.P;
    }

    public long getIndicatorAnimDuration() {
        return this.y;
    }

    public int getIndicatorColor() {
        return this.q;
    }

    public float getIndicatorCornerRadius() {
        return this.t;
    }

    public float getIndicatorHeight() {
        return this.r;
    }

    public float getIndicatorMarginBottom() {
        return this.x;
    }

    public float getIndicatorMarginLeft() {
        return this.u;
    }

    public float getIndicatorMarginRight() {
        return this.w;
    }

    public float getIndicatorMarginTop() {
        return this.v;
    }

    public int getIndicatorStyle() {
        return this.m;
    }

    public float getIndicatorWidth() {
        return this.s;
    }

    public int getTabCount() {
        return this.f;
    }

    public float getTabPadding() {
        return this.n;
    }

    public float getTabWidth() {
        return this.p;
    }

    public int getTextBold() {
        return this.L;
    }

    public int getTextSelectColor() {
        return this.J;
    }

    public int getTextUnselectColor() {
        return this.K;
    }

    public float getTextsize() {
        return this.I;
    }

    public int getUnderlineColor() {
        return this.C;
    }

    public float getUnderlineHeight() {
        return this.D;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View childAt = this.c.getChildAt(this.d);
        hi1 hi1Var = (hi1) valueAnimator.getAnimatedValue();
        float f = hi1Var.a;
        Rect rect = this.g;
        rect.left = (int) f;
        rect.right = (int) hi1Var.b;
        if (this.s >= 0.0f) {
            float width = childAt.getWidth();
            float f2 = this.s;
            int i2 = (int) (((width - f2) / 2.0f) + f);
            rect.left = i2;
            rect.right = (int) (i2 + f2);
        }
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
        float f = this.G;
        LinearLayout linearLayout = this.c;
        if (f > 0.0f) {
            Paint paint = this.j;
            paint.setStrokeWidth(f);
            paint.setColor(this.F);
            for (int i2 = 0; i2 < this.f - 1; i2++) {
                View childAt = linearLayout.getChildAt(i2);
                canvas.drawLine(childAt.getRight() + paddingLeft, this.H, childAt.getRight() + paddingLeft, height - this.H, paint);
            }
        }
        if (this.D > 0.0f) {
            int i3 = this.C;
            Paint paint2 = this.f960i;
            paint2.setColor(i3);
            if (this.E == 80) {
                float f2 = height;
                canvas.drawRect(paddingLeft, f2 - this.D, linearLayout.getWidth() + paddingLeft, f2, paint2);
            } else {
                canvas.drawRect(paddingLeft, 0.0f, linearLayout.getWidth() + paddingLeft, this.D, paint2);
            }
        }
        if (!this.z) {
            a();
        } else if (this.U) {
            this.U = false;
            a();
        }
        int i4 = this.m;
        float f3 = this.r;
        Rect rect = this.g;
        if (i4 == 1) {
            if (f3 > 0.0f) {
                int i5 = this.q;
                Paint paint3 = this.k;
                paint3.setColor(i5);
                Path path = this.l;
                path.reset();
                float f4 = height;
                path.moveTo(rect.left + paddingLeft, f4);
                path.lineTo((rect.right / 2) + (rect.left / 2) + paddingLeft, f4 - this.r);
                path.lineTo(paddingLeft + rect.right, f4);
                path.close();
                canvas.drawPath(path, paint3);
                return;
            }
            return;
        }
        float f5 = this.u;
        float f6 = this.x;
        float f7 = this.w;
        float f8 = this.v;
        GradientDrawable gradientDrawable = this.f959h;
        if (i4 != 2) {
            if (f3 > 0.0f) {
                gradientDrawable.setColor(this.q);
                if (this.B == 80) {
                    int i6 = (int) f6;
                    gradientDrawable.setBounds(((int) f5) + paddingLeft + rect.left, (height - ((int) this.r)) - i6, (paddingLeft + rect.right) - ((int) f7), height - i6);
                } else {
                    int i7 = (int) f8;
                    gradientDrawable.setBounds(((int) f5) + paddingLeft + rect.left, i7, (paddingLeft + rect.right) - ((int) f7), ((int) this.r) + i7);
                }
                gradientDrawable.setCornerRadius(this.t);
                gradientDrawable.draw(canvas);
                return;
            }
            return;
        }
        if (f3 < 0.0f) {
            this.r = (height - f8) - f6;
        }
        float f9 = this.r;
        if (f9 > 0.0f) {
            float f10 = this.t;
            if (f10 < 0.0f || f10 > f9 / 2.0f) {
                this.t = f9 / 2.0f;
            }
            gradientDrawable.setColor(this.q);
            gradientDrawable.setBounds(((int) f5) + paddingLeft + rect.left, (int) f8, (int) ((paddingLeft + rect.right) - f7), (int) (f8 + this.r));
            gradientDrawable.setCornerRadius(this.t);
            gradientDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.d != 0 && this.c.getChildCount() > 0) {
                d(this.d);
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
        d(i2);
        if (!this.z) {
            invalidate();
            return;
        }
        int i3 = this.d;
        LinearLayout linearLayout = this.c;
        View childAt = linearLayout.getChildAt(i3);
        float left = childAt.getLeft();
        hi1 hi1Var = this.V;
        hi1Var.a = left;
        hi1Var.b = childAt.getRight();
        View childAt2 = linearLayout.getChildAt(this.e);
        float left2 = childAt2.getLeft();
        hi1 hi1Var2 = this.W;
        hi1Var2.a = left2;
        float right = childAt2.getRight();
        hi1Var2.b = right;
        if (hi1Var2.a == hi1Var.a && right == hi1Var.b) {
            invalidate();
            return;
        }
        ValueAnimator valueAnimator = this.S;
        valueAnimator.setObjectValues(hi1Var2, hi1Var);
        if (this.A) {
            valueAnimator.setInterpolator(this.T);
        }
        if (this.y < 0) {
            this.y = this.A ? 500L : 250L;
        }
        valueAnimator.setDuration(this.y);
        valueAnimator.start();
    }

    public void setDividerColor(int i2) {
        this.F = i2;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.H = b(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.G = b(f);
        invalidate();
    }

    public void setIconGravity(int i2) {
        this.O = i2;
        c();
    }

    public void setIconHeight(float f) {
        this.Q = b(f);
        e();
    }

    public void setIconMargin(float f) {
        this.R = b(f);
        e();
    }

    public void setIconVisible(boolean z) {
        this.N = z;
        e();
    }

    public void setIconWidth(float f) {
        this.P = b(f);
        e();
    }

    public void setIndicatorAnimDuration(long j) {
        this.y = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.z = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.A = z;
    }

    public void setIndicatorColor(int i2) {
        this.q = i2;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.t = b(f);
        invalidate();
    }

    public void setIndicatorGravity(int i2) {
        this.B = i2;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.r = b(f);
        invalidate();
    }

    public void setIndicatorStyle(int i2) {
        this.m = i2;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.s = b(f);
        invalidate();
    }

    public void setTabData(ArrayList<Object> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            j2b.h("TabEntitys can not be NULL or EMPTY !");
            return;
        }
        ArrayList arrayList2 = this.b;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        c();
    }

    public void setTabPadding(float f) {
        this.n = b(f);
        e();
    }

    public void setTabSpaceEqual(boolean z) {
        this.o = z;
        e();
    }

    public void setTabWidth(float f) {
        this.p = b(f);
        e();
    }

    public void setTextAllCaps(boolean z) {
        this.M = z;
        e();
    }

    public void setTextBold(int i2) {
        this.L = i2;
        e();
    }

    public void setTextSelectColor(int i2) {
        this.J = i2;
        e();
    }

    public void setTextUnselectColor(int i2) {
        this.K = i2;
        e();
    }

    public void setTextsize(float f) {
        this.I = (int) ((f * this.a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
        e();
    }

    public void setUnderlineColor(int i2) {
        this.C = i2;
        invalidate();
    }

    public void setUnderlineGravity(int i2) {
        this.E = i2;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.D = b(f);
        invalidate();
    }

    public void setOnTabSelectListener(af7 af7Var) {
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
