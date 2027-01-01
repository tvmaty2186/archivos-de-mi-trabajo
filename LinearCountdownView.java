package io.bidmachine.iab.vast.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.g00;
import defpackage.sya;
import defpackage.wq4;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class LinearCountdownView extends View implements wq4 {
    public final Paint a;
    public float b;
    public float c;
    public int d;
    public int e;

    public LinearCountdownView(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = 0.0f;
        this.c = 15.0f;
        this.d = g00.a;
        this.e = 0;
        this.c = sya.d(getContext(), 4.0f);
    }

    public int getLineColor() {
        return this.d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float measuredHeight = (getMeasuredHeight() / 2.0f) + getPaddingTop();
        float f = this.c;
        Paint paint = this.a;
        paint.setStrokeWidth(f);
        paint.setColor(this.e);
        canvas.drawLine(getPaddingLeft(), measuredHeight, getPaddingLeft() + width, measuredHeight, this.a);
        paint.setColor(this.d);
        canvas.drawLine(getPaddingLeft(), measuredHeight, getPaddingLeft() + ((width * this.b) / 100.0f), measuredHeight, this.a);
    }

    @Override // defpackage.wq4
    public void setStyle(@NonNull IabElementStyle iabElementStyle) {
        this.d = iabElementStyle.getStrokeColor().intValue();
        this.e = iabElementStyle.getFillColor().intValue();
        this.c = iabElementStyle.getStrokeWidth(getContext()).floatValue();
        setAlpha(iabElementStyle.getOpacity().floatValue());
        postInvalidate();
    }

    public LinearCountdownView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint(1);
        this.b = 0.0f;
        this.c = 15.0f;
        this.d = g00.a;
        this.e = 0;
        this.c = sya.d(getContext(), 4.0f);
    }
}
