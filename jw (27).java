package com.bytedance.sdk.component.adexpress.lt;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw extends View {
    private Paint dj;
    private int fby;
    private int lt;
    private Paint lud;
    private final RectF sya;
    private Paint ul;
    private int ycx;
    private int zb;

    public jw(Context context) {
        super(context);
        this.sya = new RectF();
        ycx();
    }

    private void ycx() {
        Paint paint = new Paint();
        this.dj = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.ul = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.lud = paint3;
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.sya;
        int i2 = this.lt;
        canvas.drawRoundRect(rectF, i2, i2, this.lud);
        RectF rectF2 = this.sya;
        int i3 = this.lt;
        canvas.drawRoundRect(rectF2, i3, i3, this.dj);
        int i4 = this.ycx;
        int i5 = this.zb;
        canvas.drawLine(i4 * 0.3f, i5 * 0.3f, i4 * 0.7f, i5 * 0.7f, this.ul);
        int i6 = this.ycx;
        int i7 = this.zb;
        canvas.drawLine(i6 * 0.7f, i7 * 0.3f, i6 * 0.3f, i7 * 0.7f, this.ul);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.ycx = i2;
        this.zb = i3;
        RectF rectF = this.sya;
        int i6 = this.fby;
        rectF.set(i6, i6, i2 - i6, i3 - i6);
    }

    public void setBgColor(int i2) {
        this.lud.setStyle(Paint.Style.FILL);
        this.lud.setColor(i2);
    }

    public void setDislikeColor(int i2) {
        this.ul.setColor(i2);
    }

    public void setDislikeWidth(int i2) {
        this.ul.setStrokeWidth(i2);
    }

    public void setRadius(int i2) {
        this.lt = i2;
    }

    public void setStrokeColor(int i2) {
        this.dj.setStyle(Paint.Style.STROKE);
        this.dj.setColor(i2);
    }

    public void setStrokeWidth(int i2) {
        this.dj.setStrokeWidth(i2);
        this.fby = i2;
    }
}
