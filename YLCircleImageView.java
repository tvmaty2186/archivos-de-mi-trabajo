package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.newleaf.app.android.victor.R;
import defpackage.qe8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class YLCircleImageView extends AppCompatImageView {
    public final Context a;
    public final Paint b;
    public final Paint c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2409h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2410i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public int s;
    public boolean t;
    public int u;

    public YLCircleImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.r);
        this.d = typedArrayObtainStyledAttributes.getDimension(9, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getDimension(11, 0.0f);
        this.f = typedArrayObtainStyledAttributes.getDimension(14, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.f2409h = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        this.u = typedArrayObtainStyledAttributes.getInt(10, 0);
        this.q = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.r = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.s = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.f2410i = typedArrayObtainStyledAttributes.getDimension(12, 0.0f);
        this.j = typedArrayObtainStyledAttributes.getDimension(13, 0.0f);
        this.k = typedArrayObtainStyledAttributes.getDimension(15, 0.0f);
        this.l = typedArrayObtainStyledAttributes.getDimension(16, 0.0f);
        this.m = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.n = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.o = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        this.p = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        float f = this.d;
        if (f != 0.0f) {
            float f2 = this.e;
            this.e = f2 == 0.0f ? f : f2;
            float f3 = this.f;
            this.f = f3 == 0.0f ? f : f3;
            float f4 = this.g;
            this.g = f4 == 0.0f ? f : f4;
            float f5 = this.f2409h;
            this.f2409h = f5 != 0.0f ? f5 : f;
        }
        float f6 = this.f2410i;
        f6 = f6 == 0.0f ? this.e : f6;
        this.f2410i = f6;
        float f7 = this.j;
        f7 = f7 == 0.0f ? this.e : f7;
        this.j = f7;
        float f8 = this.k;
        f8 = f8 == 0.0f ? this.f : f8;
        this.k = f8;
        float f9 = this.l;
        f9 = f9 == 0.0f ? this.f : f9;
        this.l = f9;
        float f10 = this.m;
        f10 = f10 == 0.0f ? this.g : f10;
        this.m = f10;
        float f11 = this.n;
        f11 = f11 == 0.0f ? this.g : f11;
        this.n = f11;
        float f12 = this.o;
        f12 = f12 == 0.0f ? this.f2409h : f12;
        this.o = f12;
        float f13 = this.p;
        f13 = f13 == 0.0f ? this.f2409h : f13;
        this.p = f13;
        this.t = (this.q == 0.0f && this.r == 0.0f && f6 == 0.0f && f7 == 0.0f && f8 == 0.0f && f9 == 0.0f && f10 == 0.0f && f11 == 0.0f && f12 == 0.0f && f13 == 0.0f) ? false : true;
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.c.setStrokeWidth(this.q);
        this.c.setColor(this.s);
        if (this.t) {
            setScaleType(ImageView.ScaleType.MATRIX);
        }
    }

    public static Bitmap d(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static float f(float f, float f2) {
        return Math.max(f - f2, 0.0f);
    }

    public final void c(Canvas canvas, RectF rectF, Paint paint, float f) {
        Path path = new Path();
        path.addRoundRect(rectF, new float[]{f(this.f2410i, f), f(this.j, f), f(this.k, f), f(this.l, f), f(this.o, f), f(this.p, f), f(this.m, f), f(this.n, f)}, Path.Direction.CW);
        path.close();
        canvas.drawPath(path, paint);
    }

    public final Rect e(Bitmap bitmap, int i2, int i3) {
        int i4;
        int i5;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i6 = width * i3;
        int i7 = i2 * height;
        int i8 = 0;
        int[] iArr = {width, height};
        if (i6 == i7) {
            return new Rect(0, 0, width, height);
        }
        if (i6 > i7) {
            iArr[0] = i7 / i3;
        } else if (i6 < i7) {
            iArr[1] = i6 / i2;
        }
        boolean z = width > iArr[0];
        int i9 = this.u;
        if (i9 == 0) {
            i4 = z ? (width - iArr[0]) / 2 : 0;
            width = z ? (width + iArr[0]) / 2 : iArr[0];
            height = iArr[1];
            i5 = 0;
        } else {
            if (i9 != 1) {
                if (i9 == 2) {
                    i4 = z ? (width - iArr[0]) / 2 : 0;
                    i5 = z ? 0 : height - iArr[1];
                    width = z ? (width + iArr[0]) / 2 : iArr[0];
                    if (z) {
                        height = iArr[1];
                    }
                } else if (i9 != 3) {
                    height = 0;
                    i5 = 0;
                    width = 0;
                } else {
                    i5 = 0;
                }
                return new Rect(i8, i5, width, height);
            }
            i4 = z ? (width - iArr[0]) / 2 : 0;
            i5 = z ? 0 : (height - iArr[1]) / 2;
            width = z ? (width + iArr[0]) / 2 : iArr[0];
            height = z ? iArr[1] : (height + iArr[1]) / 2;
        }
        i8 = i4;
        return new Rect(i8, i5, width, height);
    }

    public Paint getBorderPaint() {
        return this.c;
    }

    public Paint getPaint() {
        return this.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (drawable == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0 || !this.t) {
            super.onDraw(canvas);
        } else {
            RectF rectF = new RectF(paddingLeft, paddingTop, measuredWidth - paddingRight, measuredHeight - paddingBottom);
            int iSaveLayer = canvas.saveLayer(rectF, null, 31);
            Paint paint = this.b;
            c(canvas, rectF, paint, 0.0f);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            try {
                try {
                    Bitmap bitmapD = d(drawable);
                    canvas.drawBitmap(bitmapD, e(bitmapD, (int) rectF.width(), (int) rectF.height()), rectF, paint);
                } catch (Exception unused) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.book_img_default);
                    drawable2.setBounds(0, 0, getWidth(), getHeight());
                    drawable2.draw(canvas);
                }
                paint.setXfermode(null);
                canvas.restoreToCount(iSaveLayer);
            } catch (Throwable th) {
                paint.setXfermode(null);
                canvas.restoreToCount(iSaveLayer);
                throw th;
            }
        }
        if (this.q != 0.0f) {
            RectF rectF2 = new RectF(paddingLeft, paddingTop, measuredWidth - paddingRight, measuredHeight - paddingBottom);
            float f = this.q / 2.0f;
            rectF2.inset(f, f);
            c(canvas, rectF2, this.c, f);
        }
    }

    public void setBorderColor(int i2) {
        this.s = i2;
        this.c.setColor(i2);
    }

    public void setBorderSpace(float f) {
        this.r = f;
    }

    public void setBorderWidth(float f) {
        this.q = f;
        this.c.setStrokeWidth(f);
    }

    public void setBottomLeftRadius(float f) {
        setBottomLeftRadius_x(f);
        setBottomLeftRadius_y(f);
    }

    public void setBottomLeftRadius_x(float f) {
        this.m = f;
    }

    public void setBottomLeftRadius_y(float f) {
        this.n = f;
    }

    public void setBottomRightRadius(float f) {
        setBottomRightRadius_x(f);
        setBottomRightRadius_y(f);
    }

    public void setBottomRightRadius_x(float f) {
        this.o = f;
    }

    public void setBottomRightRadius_y(float f) {
        this.p = f;
    }

    public void setCircle(boolean z) {
        this.t = z;
    }

    public void setRadius(float f) {
        setTopLeftRadius(f);
        setTopRightRadius(f);
        setBottomLeftRadius(f);
        setBottomRightRadius(f);
    }

    public void setStyleType(int i2) {
        this.u = i2;
    }

    public void setTopLeftRadius(float f) {
        setTopLeftRadius_x(f);
        setTopLeftRadius_y(f);
    }

    public void setTopLeftRadius_x(float f) {
        this.f2410i = f;
    }

    public void setTopLeftRadius_y(float f) {
        this.j = f;
    }

    public void setTopRightRadius(float f) {
        setTopRightRadius_x(f);
        setTopRightRadius_y(f);
    }

    public void setTopRightRadius_x(float f) {
        this.k = f;
    }

    public void setTopRightRadius_y(float f) {
        this.l = f;
    }
}
