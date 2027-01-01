package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import defpackage.l2c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class pmi extends com.bytedance.sdk.openadsdk.core.lt.dj {
    private final Matrix dj;
    private BitmapShader lt;
    private final RectF lud;
    private int sya;
    private final Paint ycx;
    private int zb;

    public pmi(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.zb = 25;
        this.sya = 25;
        this.lud = new RectF();
        Paint paint = new Paint();
        this.ycx = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.dj = new Matrix();
    }

    private Bitmap ycx(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapYcx;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && l2c.r(drawable)) {
            super.onDraw(canvas);
            return;
        }
        if (this.lt == null && (bitmapYcx = ycx(drawable)) != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.lt = new BitmapShader(bitmapYcx, tileMode, tileMode);
            float fMax = (bitmapYcx.getWidth() == getWidth() && bitmapYcx.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapYcx.getWidth(), (getHeight() * 1.0f) / bitmapYcx.getHeight());
            this.dj.setScale(fMax, fMax);
            this.lt.setLocalMatrix(this.dj);
        }
        BitmapShader bitmapShader = this.lt;
        if (bitmapShader == null) {
            super.onDraw(canvas);
        } else {
            this.ycx.setShader(bitmapShader);
            canvas.drawRoundRect(this.lud, this.zb, this.sya, this.ycx);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.lud.set(0.0f, 0.0f, i2, i3);
    }

    public void setXRound(int i2) {
        this.zb = i2;
        postInvalidate();
    }

    public void setYRound(int i2) {
        this.sya = i2;
        postInvalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.lt = null;
    }

    public pmi(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public pmi(Context context) {
        this(context, null);
    }
}
