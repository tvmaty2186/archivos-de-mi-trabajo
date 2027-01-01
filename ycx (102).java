package com.bytedance.sdk.openadsdk.core.ry.zb.lud;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.lud;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends View {
    private int dj;
    private lud ea;
    private int fby;
    private String jc;
    private int jw;
    private float lt;
    private int lud;
    private ValueAnimator ok;
    private int ry;
    private RectF sya;
    private float ul;
    private float xkz;
    private Paint ycx;
    private Paint zb;

    public ycx(Context context) {
        super(context);
        this.dj = com.bytedance.adsdk.ugeno.fby.ycx.ycx("#FFD813");
        this.lud = com.bytedance.adsdk.ugeno.fby.ycx.ycx("rgba(0, 0, 0, 0.5)");
        this.lt = 3.0f;
        this.ul = 0.0f;
        this.fby = 0;
        this.jw = 100;
        this.jc = "line";
        this.ry = 1000;
        setBackgroundColor(0);
        ycx();
    }

    private void ycx(Canvas canvas) {
        float f;
        int i2;
        float f2 = this.lt / 2.0f;
        this.sya.set(f2, f2, getWidth() - f2, getHeight() - f2);
        Paint paint = this.ycx;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.ycx.setStrokeWidth(this.lt);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (getWidth() / 2.0f) - f2, this.ycx);
        boolean zEquals = TextUtils.equals(this.jc, "ring_reverse");
        float f3 = this.xkz;
        if (zEquals) {
            f = f3 * (-360.0f);
            i2 = this.jw;
        } else {
            f = f3 * 360.0f;
            i2 = this.jw;
        }
        float f4 = f / i2;
        this.zb.setStyle(style);
        this.zb.setStrokeWidth(this.lt);
        float f5 = this.ul;
        Paint paint2 = this.zb;
        if (f5 <= 0.0f) {
            paint2.setStrokeCap(Paint.Cap.SQUARE);
        } else {
            paint2.setStrokeCap(Paint.Cap.ROUND);
        }
        canvas.drawArc(this.sya, -90.0f, f4, false, this.zb);
    }

    private void zb(Canvas canvas) {
        Paint paint = this.ycx;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        float width = getWidth();
        float f = this.lt;
        float f2 = this.ul;
        canvas.drawRoundRect(0.0f, 0.0f, width, f, f2, f2, this.ycx);
        float width2 = (getWidth() * this.xkz) / this.jw;
        this.zb.setStyle(style);
        if (!TextUtils.equals(this.jc, "line_reverse")) {
            float f3 = this.lt;
            float f4 = this.ul;
            canvas.drawRoundRect(0.0f, 0.0f, width2, f3, f4, f4, this.zb);
        } else {
            float width3 = getWidth() - width2;
            float width4 = getWidth();
            float f5 = this.lt;
            float f6 = this.ul;
            canvas.drawRoundRect(width3, 0.0f, width4, f5, f6, f6, this.zb);
        }
    }

    public int getMaxProgress() {
        return this.jw;
    }

    public int getProgress() {
        return this.fby;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.ok;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (TextUtils.equals(this.jc, "ring") || TextUtils.equals(this.jc, "ring_reverse")) {
            ycx(canvas);
        } else {
            zb(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        lud ludVar = this.ea;
        if (ludVar != null) {
            int[] iArrYcx = ludVar.ycx(i2, i3);
            super.onMeasure(iArrYcx[0], iArrYcx[1]);
        } else {
            super.onMeasure(i2, i3);
        }
        if (TextUtils.equals(this.jc, "ring") || TextUtils.equals(this.jc, "ring_reverse")) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            setMeasuredDimension(iMin, iMin);
        } else {
            setMeasuredDimension(getMeasuredWidth(), (int) this.lt);
        }
        lud ludVar2 = this.ea;
        if (ludVar2 != null) {
            ludVar2.lud();
        }
    }

    public void setAnimationDuration(int i2) {
        this.ry = i2;
        this.ok.setDuration(i2);
    }

    public void setMaxProgress(int i2) {
        this.jw = i2;
        invalidate();
    }

    public void setProgress(int i2) {
        int iMin = Math.min(i2, this.jw);
        this.fby = iMin;
        if (iMin < 0) {
            this.fby = 0;
        }
        ValueAnimator valueAnimator = this.ok;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.ok.setFloatValues(this.xkz, this.fby);
            this.ok.start();
        }
    }

    public ycx zb(int i2) {
        this.ycx.setColor(i2);
        return this;
    }

    public ycx zb(float f) {
        this.ul = f;
        return this;
    }

    private void ycx() {
        Paint paint = new Paint(1);
        this.ycx = paint;
        paint.setColor(this.lud);
        Paint paint2 = this.ycx;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.zb = paint3;
        paint3.setColor(this.dj);
        this.zb.setStyle(style);
        this.sya = new RectF();
        this.xkz = this.fby;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(new float[0]);
        this.ok = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.ry);
        this.ok.setInterpolator(new LinearInterpolator());
        this.ok.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.lud.ycx.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ycx.this.xkz = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ycx.this.invalidate();
            }
        });
    }

    public ycx ycx(int i2) {
        this.zb.setColor(i2);
        return this;
    }

    public ycx ycx(float f) {
        this.lt = f;
        invalidate();
        return this;
    }

    public ycx ycx(String str) {
        this.jc = str;
        return this;
    }

    public void ycx(lud ludVar) {
        this.ea = ludVar;
    }
}
