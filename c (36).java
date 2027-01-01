package io.bidmachine.rendering.internal.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import defpackage.i5c;
import defpackage.jx;
import defpackage.k4c;
import defpackage.k8c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c extends View implements k4c, k8c {
    public final Paint a;
    public float b;
    public int c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        context.getClass();
        this.a = new Paint(1);
        this.c = i5c.b;
    }

    @Override // defpackage.k4c
    public final void a(jx jxVar) {
        jxVar.getClass();
        Integer num = jxVar.j;
        if (num != null) {
            this.d = num.intValue();
        }
        Integer num2 = jxVar.f3441i;
        if (num2 != null) {
            this.c = num2.intValue();
        }
    }

    @Override // defpackage.k8c
    public final void c(long j, long j2, float f) {
        this.b = f;
        postInvalidate();
    }

    public final int getLineBackgroundColor() {
        return this.d;
    }

    public final int getLineColor() {
        return this.c;
    }

    @NotNull
    public final Paint getLinePaint() {
        return this.a;
    }

    public final float getPercent() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float measuredHeight = (getMeasuredHeight() / 2.0f) + getPaddingTop();
        int i2 = this.d;
        Paint paint = this.a;
        paint.setColor(i2);
        canvas.drawLine(getPaddingLeft(), measuredHeight, getPaddingLeft() + width, measuredHeight, paint);
        paint.setColor(this.c);
        canvas.drawLine(getPaddingLeft(), measuredHeight, getPaddingLeft() + ((width * this.b) / 100.0f), measuredHeight, paint);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.a.setStrokeWidth(getMeasuredHeight());
    }

    public final void setLineBackgroundColor(int i2) {
        this.d = i2;
    }

    public final void setLineColor(int i2) {
        this.c = i2;
    }

    public final void setPercent(float f) {
        this.b = f;
    }

    public static /* synthetic */ void getLineBackgroundColor$annotations() {
    }

    public static /* synthetic */ void getLineColor$annotations() {
    }

    public static /* synthetic */ void getLinePaint$annotations() {
    }

    public static /* synthetic */ void getPercent$annotations() {
    }
}
