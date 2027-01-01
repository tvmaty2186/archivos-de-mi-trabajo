package com.newleaf.app.android.victor.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.annotation.Nullable;
import defpackage.cr0;
import defpackage.qe8;
import defpackage.u3a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class SwitchButton extends View implements View.OnClickListener {
    public final int a;
    public final int b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    public final int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2399i;
    public u3a j;
    public boolean k;
    public final Context l;
    public boolean m;
    public ValueAnimator n;

    public SwitchButton(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = -16711936;
        this.b = Color.parseColor("#CCCCCC");
        this.e = new RectF();
        this.f = -1;
        this.g = false;
        this.m = false;
        this.l = context;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.o, i2, 0);
            this.a = typedArrayObtainStyledAttributes.getColor(1, -16711936);
            this.b = typedArrayObtainStyledAttributes.getColor(4, Color.parseColor("#CCCCCC"));
            this.f = typedArrayObtainStyledAttributes.getColor(3, -1);
            this.g = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.k = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.d = paint2;
        paint.setColor(this.b);
        paint.setAntiAlias(true);
        paint2.setColor(this.f);
        paint2.setAntiAlias(true);
        setOnClickListener(this);
        setClickable(!this.k);
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.g ? getHeight() / 2 : getWidth() - (getHeight() / 2), this.g ? getWidth() - (getHeight() / 2) : getHeight() / 2);
        this.n = valueAnimatorOfInt;
        valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
        this.n.setDuration(300L);
        this.n.addUpdateListener(new cr0(this, 7));
        this.n.start();
        u3a u3aVar = this.j;
        if (u3aVar == null || !z) {
            return;
        }
        u3aVar.g(this.g);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return this.m;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.k) {
            return;
        }
        this.m = true;
        this.g = !this.g;
        a(true);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.e;
        rectF.set(0.0f, 0.0f, width, height);
        this.f2398h = (getHeight() / 2) - ((int) TypedValue.applyDimension(1, 2.0f, getContext().getResources().getDisplayMetrics()));
        boolean z = this.k;
        Paint paint = this.c;
        if (z) {
            paint.setAlpha(10);
        }
        paint.setColor(this.g ? this.a : this.b);
        canvas.drawRoundRect(rectF, getHeight() / 2, getHeight() / 2, paint);
        if (this.f2399i == 0) {
            if (this.g) {
                this.f2399i = getWidth() - (getHeight() / 2);
            } else {
                this.f2399i = ((int) TypedValue.applyDimension(1, 2.0f, getContext().getResources().getDisplayMetrics())) + this.f2398h;
            }
        }
        canvas.drawCircle(this.f2399i, getHeight() / 2, this.f2398h, this.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        if (mode == Integer.MIN_VALUE) {
            size = (int) TypedValue.applyDimension(1, 80.0f, getContext().getResources().getDisplayMetrics());
            int i4 = size / 2;
            size2 = Math.min(i4, i4);
        } else if (mode2 == Integer.MIN_VALUE && mode == 1073741824) {
            int i5 = size / 2;
            size2 = Math.min(i5, i5);
        }
        setMeasuredDimension(size, size2);
    }

    public void setChecked(boolean z) {
        this.g = z;
        this.m = false;
        a(true);
    }

    public void setCheckedNotAnim(boolean z) {
        this.f2399i = 0;
        this.g = z;
        invalidate();
    }

    public void setDisable(boolean z) {
        this.k = z;
        setOnClickListener(this);
        setClickable(!this.k);
    }

    public void setSwitchListener(u3a u3aVar) {
        this.j = u3aVar;
    }

    public SwitchButton(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwitchButton(Context context) {
        this(context, null);
    }
}
