package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dy extends com.bytedance.sdk.openadsdk.core.lt.fby {
    private int sya;
    private Paint ycx;
    private RectF zb;

    public dy(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.sya = 0;
        ycx();
    }

    private void ycx() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.ycx = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.ycx.setColor(Color.parseColor("#99333333"));
        this.ycx.setAntiAlias(true);
        this.ycx.setStrokeWidth(0.0f);
        this.zb = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.zb;
        float f = rectF.bottom;
        canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, this.ycx);
        canvas.translate((this.zb.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lt.fby, android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            this.zb.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        int iMeasureText = (int) getPaint().measureText("00");
        this.sya = iMeasureText;
        if (measuredWidth < iMeasureText) {
            measuredWidth = iMeasureText;
        }
        int iA = jl5.a(measuredHeight, 2, 2, measuredWidth);
        setMeasuredDimension(iA, measuredHeight);
        this.zb.set(0.0f, 0.0f, iA, measuredHeight);
    }

    public dy(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public dy(Context context) {
        this(context, null);
    }
}
