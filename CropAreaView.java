package com.alexvasilkov.gestures.commons;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.alexvasilkov.gestures.Settings$Fit;
import com.alexvasilkov.gestures.views.GestureImageView;
import defpackage.je8;
import defpackage.og9;
import defpackage.rq3;
import defpackage.sa2;
import defpackage.sw1;
import defpackage.tb4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class CropAreaView extends View {
    public static final int s = Color.argb(160, 0, 0, 0);
    public static final Rect t = new Rect();
    public static final RectF u = new RectF();
    public final RectF a;
    public float b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f482i;
    public final rq3 j;
    public int k;
    public int l;
    public float m;
    public final int n;
    public final int o;
    public float p;
    public float q;
    public GestureImageView r;

    public CropAreaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new RectF();
        this.b = 0.0f;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        Paint paint = new Paint();
        this.f481h = paint;
        Paint paint2 = new Paint();
        this.f482i = paint2;
        this.j = new rq3();
        new sw1(this);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setAntiAlias(true);
        paint.setAntiAlias(true);
        float fV = sa2.V(getContext(), 2.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, je8.a);
        this.k = typedArrayObtainStyledAttributes.getColor(1, s);
        this.l = typedArrayObtainStyledAttributes.getColor(2, -1);
        this.m = typedArrayObtainStyledAttributes.getDimension(3, fV);
        this.n = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.o = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.p = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.q = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        float f = z ? 1.0f : 0.0f;
        this.g = f;
        this.b = f;
    }

    public static float a(float f, float f2, float f3, float f4, float f5) {
        float f6;
        if (f - f4 < f2) {
            f6 = (f4 + f2) - f;
        } else {
            f6 = f5 - f < f2 ? (f - f5) + f2 : 0.0f;
        }
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (1.0f - ((float) Math.sqrt(1.0f - (((f6 * f6) / f2) / f2)))) * f3;
    }

    public final void b() {
        GestureImageView gestureImageView = this.r;
        og9 og9Var = gestureImageView == null ? null : gestureImageView.getController().C;
        if (og9Var == null || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float f = this.q;
        if (f > 0.0f || f == -1.0f) {
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            float f2 = this.q;
            if (f2 == -1.0f) {
                f2 = og9Var.f / og9Var.g;
            }
            float f3 = width;
            float f4 = height;
            if (f2 > f3 / f4) {
                og9Var.e = true;
                og9Var.c = width;
                og9Var.d = (int) (f3 / f2);
            } else {
                og9Var.e = true;
                og9Var.c = (int) (f4 * f2);
                og9Var.d = height;
            }
            this.r.getController().j();
        }
        RectF rectF = this.d;
        RectF rectF2 = this.a;
        rectF.set(rectF2);
        Rect rect = t;
        tb4.c(og9Var, rect);
        RectF rectF3 = this.e;
        rectF3.set(rect);
        this.j.b = true;
        float f5 = this.g;
        rectF2.set(rectF3);
        this.b = f5;
        RectF rectF4 = this.c;
        rectF4.set(rectF3);
        float f6 = -(this.m * 0.5f);
        rectF4.inset(f6, f6);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.b;
        RectF rectF = this.a;
        Paint paint = this.f481h;
        if (f == 0.0f || isInEditMode()) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.k);
            float width = canvas.getWidth();
            float f2 = rectF.top;
            RectF rectF2 = u;
            rectF2.set(0.0f, 0.0f, width, f2);
            canvas.drawRect(rectF2, paint);
            rectF2.set(0.0f, rectF.bottom, canvas.getWidth(), canvas.getHeight());
            canvas.drawRect(rectF2, paint);
            rectF2.set(0.0f, rectF.top, rectF.left, rectF.bottom);
            canvas.drawRect(rectF2, paint);
            rectF2.set(rectF.right, rectF.top, canvas.getWidth(), rectF.bottom);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.k);
            canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
            canvas.drawPaint(paint);
            canvas.drawRoundRect(rectF, rectF.width() * this.b * 0.5f, rectF.height() * this.b * 0.5f, this.f482i);
            canvas.restore();
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(this.l);
        float f3 = this.p;
        if (f3 == 0.0f) {
            f3 = this.m * 0.5f;
        }
        paint.setStrokeWidth(f3);
        float fWidth = rectF.width() * this.b * 0.5f;
        float fHeight = rectF.height() * this.b * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = this.o;
            if (i3 >= i4) {
                break;
            }
            int i5 = i3 + 1;
            float fWidth2 = ((rectF.width() / (i4 + 1)) * i5) + rectF.left;
            float fA = a(fWidth2, fWidth, fHeight, rectF.left, rectF.right);
            canvas.drawLine(fWidth2, rectF.top + fA, fWidth2, rectF.bottom - fA, paint);
            i3 = i5;
        }
        while (true) {
            int i6 = this.n;
            if (i2 >= i6) {
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(this.l);
                paint.setStrokeWidth(this.m);
                canvas.drawRoundRect(this.c, fWidth, fHeight, paint);
                return;
            }
            i2++;
            float fHeight2 = ((rectF.height() / (i6 + 1)) * i2) + rectF.top;
            float fA2 = a(fHeight2, fHeight, fWidth, rectF.top, rectF.bottom);
            canvas.drawLine(rectF.left + fA2, fHeight2, rectF.right - fA2, fHeight2, paint);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        b();
        GestureImageView gestureImageView = this.r;
        if (gestureImageView != null) {
            gestureImageView.getController().h();
        }
        if (isInEditMode()) {
            float paddingLeft = (i2 - getPaddingLeft()) - getPaddingRight();
            float paddingTop = (i3 - getPaddingTop()) - getPaddingBottom();
            float f = this.q;
            if (f <= 0.0f) {
                paddingLeft = i2;
                paddingTop = i3;
            } else if (f > paddingLeft / paddingTop) {
                paddingTop = paddingLeft / f;
            } else {
                paddingLeft = paddingTop * f;
            }
            float f2 = i2;
            float f3 = i3;
            RectF rectF = this.a;
            rectF.set((f2 - paddingLeft) * 0.5f, (f3 - paddingTop) * 0.5f, (f2 + paddingLeft) * 0.5f, (f3 + paddingTop) * 0.5f);
            this.c.set(rectF);
        }
    }

    public void setAspect(float f) {
        this.q = f;
    }

    public void setBackColor(int i2) {
        this.k = i2;
        invalidate();
    }

    public void setBorderColor(int i2) {
        this.l = i2;
        invalidate();
    }

    public void setBorderWidth(float f) {
        this.m = f;
        invalidate();
    }

    public void setImageView(GestureImageView gestureImageView) {
        this.r = gestureImageView;
        og9 og9Var = gestureImageView.getController().C;
        og9Var.p = Settings$Fit.OUTSIDE;
        og9Var.n = true;
        og9Var.s = false;
        b();
    }

    public void setRounded(boolean z) {
        this.f = this.b;
        this.g = z ? 1.0f : 0.0f;
    }

    public void setRulesWidth(float f) {
        this.p = f;
        invalidate();
    }
}
