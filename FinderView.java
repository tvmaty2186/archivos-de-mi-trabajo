package com.alexvasilkov.gestures.commons;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import defpackage.og9;
import defpackage.sa2;
import defpackage.tb4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class FinderView extends View {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f483h = Color.argb(128, 0, 0, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Rect f484i = new Rect();
    public final RectF a;
    public float b;
    public final RectF c;
    public final Paint d;
    public final Paint e;
    public int f;
    public og9 g;

    public FinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new RectF();
        this.b = 0.0f;
        this.c = new RectF();
        Paint paint = new Paint();
        this.d = paint;
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        setBackColor(f483h);
        setBorderColor(-1);
        setBorderWidth(sa2.V(getContext(), 2.0f));
    }

    public final void a() {
        if (this.g == null || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        og9 og9Var = this.g;
        Rect rect = f484i;
        tb4.c(og9Var, rect);
        RectF rectF = this.a;
        rectF.set(rect);
        rectF.offset(getPaddingLeft(), getPaddingTop());
        RectF rectF2 = this.c;
        rectF2.set(rectF);
        float f = -(this.d.getStrokeWidth() * 0.5f);
        rectF2.inset(f, f);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.b * 0.5f;
        RectF rectF = this.a;
        float fWidth = rectF.width() * f;
        float fHeight = rectF.height() * this.b * 0.5f;
        canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        canvas.drawColor(this.f);
        canvas.drawRoundRect(rectF, fWidth, fHeight, this.e);
        canvas.restore();
        canvas.drawRoundRect(this.c, fWidth, fHeight, this.d);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        a();
    }

    public void setBackColor(int i2) {
        this.f = i2;
    }

    public void setBorderColor(int i2) {
        this.d.setColor(i2);
    }

    public void setBorderWidth(float f) {
        this.d.setStrokeWidth(f);
    }

    public void setRounded(boolean z) {
        this.b = z ? 1.0f : 0.0f;
        a();
    }

    public void setSettings(og9 og9Var) {
        this.g = og9Var;
        a();
    }
}
