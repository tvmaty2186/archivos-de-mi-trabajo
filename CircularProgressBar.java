package io.bidmachine.iab.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import defpackage.k71;
import defpackage.l71;
import defpackage.sya;
import defpackage.wq4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class CircularProgressBar extends ProgressBar implements wq4 {
    public l71 a;
    public final Paint b;

    public CircularProgressBar(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
        a(context);
    }

    public final void a(Context context) {
        float f = getResources().getDisplayMetrics().density;
        int iD = sya.d(context, 8.0f);
        setPadding(iD, iD, iD, iD);
        l71 l71Var = new l71(context);
        this.a = l71Var;
        float f2 = f * 4.0f;
        k71 k71Var = l71Var.a;
        k71Var.g = f2;
        k71Var.b.setStrokeWidth(f2);
        l71Var.invalidateSelf();
        l71 l71Var2 = this.a;
        int[] iArr = {-65536};
        k71 k71Var2 = l71Var2.a;
        k71Var2.f3462h = iArr;
        int i2 = iArr[0];
        k71Var2.f3463i = 0;
        k71Var2.o = i2;
        l71Var2.invalidateSelf();
        l71 l71Var3 = this.a;
        l71Var3.a.b.setStrokeCap(Paint.Cap.ROUND);
        l71Var3.invalidateSelf();
        setIndeterminateDrawable(this.a);
        setIndeterminate(true);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, this.b);
        super.onDraw(canvas);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        l71 l71Var = this.a;
        l71Var.a.m = (Math.min(measuredWidth, measuredHeight) / 2.0f) - this.a.a.g;
        l71Var.invalidateSelf();
    }

    public void setColorSchemeColors(int... iArr) {
        l71 l71Var = this.a;
        k71 k71Var = l71Var.a;
        k71Var.f3462h = iArr;
        k71Var.f3463i = 0;
        int i2 = iArr[0];
        k71Var.f3463i = 0;
        k71Var.o = i2;
        l71Var.invalidateSelf();
    }

    public void setProgressBackgroundColor(int i2) {
        this.b.setColor(i2);
    }

    @Override // defpackage.wq4
    public void setStyle(@NonNull IabElementStyle iabElementStyle) {
        l71 l71Var = this.a;
        float fFloatValue = iabElementStyle.getStrokeWidth(getContext()).floatValue();
        k71 k71Var = l71Var.a;
        k71Var.g = fFloatValue;
        k71Var.b.setStrokeWidth(fFloatValue);
        l71Var.invalidateSelf();
        l71 l71Var2 = this.a;
        int[] iArr = {iabElementStyle.getStrokeColor().intValue()};
        k71 k71Var2 = l71Var2.a;
        k71Var2.f3462h = iArr;
        int i2 = iArr[0];
        k71Var2.f3463i = 0;
        k71Var2.o = i2;
        l71Var2.invalidateSelf();
        this.b.setColor(iabElementStyle.getFillColor().intValue());
        postInvalidate();
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
        a(context);
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
        a(context);
    }
}
