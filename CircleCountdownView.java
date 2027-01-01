package io.bidmachine.iab.vast.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.g00;
import defpackage.sya;
import defpackage.wq4;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class CircleCountdownView extends View implements wq4 {
    public Bitmap a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public final float f;
    public final RectF g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f3189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3190i;
    public float j;
    public float k;
    public Paint l;
    public Paint m;
    public Rect n;
    public RectF o;
    public Paint p;
    public Paint q;
    public float r;
    public int s;

    public CircleCountdownView(Context context) {
        super(context);
        this.c = g00.a;
        this.d = g00.b;
        this.e = false;
        this.f = 0.071428575f;
        this.g = new RectF();
        this.f3189h = new RectF();
        this.f3190i = 54.0f;
        this.j = 54.0f;
        this.k = 5.0f;
        this.r = 100.0f;
        setLayerType(1, null);
        this.k = sya.d(context, 3.0f);
    }

    public final float a(float f, boolean z) {
        float fWidth = this.g.width();
        if (z) {
            fWidth -= this.k * 2.0f;
        }
        float fSqrt = (float) (Math.sqrt(2.0d) * ((double) (fWidth / 2.0f)));
        return fSqrt - ((f * fSqrt) * 2.0f);
    }

    public final void b() {
        float fMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float f = fMin / 2.0f;
        float width = (getWidth() / 2.0f) - f;
        float height = (getHeight() / 2.0f) - f;
        RectF rectF = this.g;
        rectF.set(width, height, width + fMin, fMin + height);
        this.f3190i = rectF.centerX();
        this.j = rectF.centerY();
        float f2 = rectF.left;
        float f3 = this.k / 2.0f;
        this.f3189h.set(f2 + f3, rectF.top + f3, rectF.right - f3, rectF.bottom - f3);
    }

    public final void c(float f, int i2) {
        if (this.a == null || f == 100.0f) {
            this.r = f;
            this.s = i2;
            postInvalidate();
        }
    }

    public int getAccentColor() {
        return this.c;
    }

    public int getBackgroundColor() {
        return this.d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.s == 0 && this.a == null) {
            return;
        }
        if (this.l == null) {
            this.l = new Paint(1);
        }
        float f = 360.0f - ((this.r * 360.0f) * 0.01f);
        this.l.setColor(this.d);
        Paint paint = this.l;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        canvas.drawArc(this.g, 0.0f, 360.0f, false, this.l);
        this.l.setColor(this.c);
        Paint paint2 = this.l;
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        this.l.setStrokeWidth(this.k);
        Paint paint3 = this.l;
        RectF rectF = this.f3189h;
        canvas.drawArc(rectF, 270.0f, f, false, paint3);
        Bitmap bitmap = this.a;
        if (bitmap == null) {
            if (this.m == null) {
                Paint paint4 = new Paint(1);
                this.m = paint4;
                paint4.setAntiAlias(true);
                this.m.setStyle(style);
                this.m.setTextAlign(Paint.Align.CENTER);
            }
            String strValueOf = String.valueOf(this.s);
            this.m.setColor(this.c);
            this.m.setTypeface(Typeface.create(Typeface.DEFAULT, this.b));
            this.m.setTextSize(a(this.f, true));
            canvas.drawText(strValueOf, this.f3190i, this.j - ((this.m.ascent() + this.m.descent()) / 2.0f), this.m);
            return;
        }
        if (this.p == null) {
            Paint paint5 = new Paint(7);
            this.p = paint5;
            paint5.setStyle(style);
            this.p.setAntiAlias(true);
        }
        if (this.n == null) {
            this.n = new Rect();
        }
        if (this.o == null) {
            this.o = new RectF();
        }
        float fA = a(0.0f, this.e);
        float f2 = fA / 2.0f;
        float f3 = this.f3190i - f2;
        float f4 = this.j - f2;
        this.n.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        this.o.set(f3, f4, f3 + fA, fA + f4);
        this.p.setColorFilter(new PorterDuffColorFilter(this.c, PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, this.n, this.o, this.p);
        if (this.e) {
            if (this.q == null) {
                Paint paint6 = new Paint(1);
                this.q = paint6;
                paint6.setStyle(style2);
            }
            this.q.setStrokeWidth(this.k);
            this.q.setColor(this.c);
            canvas.drawArc(rectF, 0.0f, 360.0f, false, this.q);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        b();
    }

    public void setImage(@Nullable Bitmap bitmap) {
        this.a = bitmap;
        if (bitmap != null) {
            this.r = 100.0f;
        }
        postInvalidate();
    }

    @Override // defpackage.wq4
    public void setStyle(@NonNull IabElementStyle iabElementStyle) {
        this.b = iabElementStyle.getFontStyle().intValue();
        this.c = iabElementStyle.getStrokeColor().intValue();
        this.d = iabElementStyle.getFillColor().intValue();
        this.e = iabElementStyle.isOutlined().booleanValue();
        this.k = iabElementStyle.getStrokeWidth(getContext()).floatValue();
        setPadding(iabElementStyle.getPaddingLeft(getContext()).intValue(), iabElementStyle.getPaddingTop(getContext()).intValue(), iabElementStyle.getPaddingRight(getContext()).intValue(), iabElementStyle.getPaddingBottom(getContext()).intValue());
        setAlpha(iabElementStyle.getOpacity().floatValue());
        b();
        postInvalidate();
    }

    public CircleCountdownView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = g00.a;
        this.d = g00.b;
        this.e = false;
        this.f = 0.071428575f;
        this.g = new RectF();
        this.f3189h = new RectF();
        this.f3190i = 54.0f;
        this.j = 54.0f;
        this.k = 5.0f;
        this.r = 100.0f;
        setLayerType(1, null);
        this.k = sya.d(context, 3.0f);
    }
}
