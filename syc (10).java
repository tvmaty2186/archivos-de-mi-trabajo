package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public class syc extends com.bytedance.sdk.openadsdk.core.lt.dj {
    private Paint ycx;
    private RectF zb;

    public syc(Context context) {
        super(context);
        ycx();
    }

    private void ycx() {
        Paint paint = new Paint();
        this.ycx = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.ycx.setColor(Color.parseColor("#99333333"));
        this.ycx.setAntiAlias(true);
        this.ycx.setStrokeWidth(0.0f);
        this.zb = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.zb;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.ycx);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lt.dj, android.widget.ImageView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.zb.right == getMeasuredWidth() && this.zb.bottom == getMeasuredHeight()) {
            return;
        }
        this.zb.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }
}
