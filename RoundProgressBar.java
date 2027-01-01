package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.newleaf.app.android.victor.R;
import defpackage.dv9;
import defpackage.qe8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class RoundProgressBar extends View {
    public final Paint a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2383i;
    public final int j;
    public final int k;

    public RoundProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = -90;
        this.a = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.l);
        this.b = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.c = typedArrayObtainStyledAttributes.getColor(2, -7829368);
        this.d = typedArrayObtainStyledAttributes.getColor(4, -7829368);
        float dimension = typedArrayObtainStyledAttributes.getDimension(5, getResources().getDimensionPixelSize(R.dimen.round_progress_text_size));
        this.e = dimension;
        this.k = (int) (dimension * 0.4f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(1, getResources().getDimensionPixelSize(R.dimen.round_progress_border_width));
        this.f = dimension2;
        this.g = dimension2 * 0.5f;
        if (typedArrayObtainStyledAttributes.getInteger(3, 1) == 2) {
            Paint.Style style = Paint.Style.FILL_AND_STROKE;
        } else {
            Paint.Style style2 = Paint.Style.STROKE;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getMax() {
        return this.f2382h;
    }

    public int getValue() {
        return this.f2383i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = (int) (getWidth() * 0.5f);
        float f = width;
        int i2 = (int) (f - this.g);
        int i3 = this.b;
        Paint paint = this.a;
        paint.setColor(i3);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        canvas.drawCircle(f, f, f, paint);
        int i4 = (int) ((this.f2383i * 100.0f) / this.f2382h);
        paint.setStrokeWidth(0.0f);
        paint.setColor(this.d);
        paint.setTextSize(this.e);
        canvas.drawText(dv9.f(i4, "%"), f - (paint.measureText(i4 + "%") * 0.5f), this.k + width, paint);
        if (this.f2383i > 0) {
            paint.setStrokeWidth(this.f);
            paint.setColor(this.c);
            float f2 = width - i2;
            float f3 = width + i2;
            RectF rectF = new RectF(f2, f2, f3, f3);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawArc(rectF, this.j, (int) ((i4 * 360) / 100.0f), false, paint);
        }
    }

    public void setMax(int i2) {
        this.f2382h = i2;
    }

    public synchronized void setValue(int i2) {
        this.f2383i = Math.min(this.f2382h, Math.max(0, i2));
        postInvalidate();
    }
}
