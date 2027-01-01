package com.bytedance.sdk.openadsdk.syc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends View {
    private float sya;
    private final Paint ycx;
    private float zb;

    public ycx(Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint paint = new Paint();
        this.ycx = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.sya;
        if (f > 0.0f) {
            float f2 = this.zb;
            canvas.drawLine(0.0f, f2, f, f2, this.ycx);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        float f = i3;
        this.zb = (1.0f * f) / 2.0f;
        this.ycx.setStrokeWidth(f);
    }

    public void setProgress(float f) {
        this.sya = getWidth() * f;
        invalidate();
    }
}
