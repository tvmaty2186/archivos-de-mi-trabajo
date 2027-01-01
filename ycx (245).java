package com.bytedance.adsdk.ugeno.jc.lt;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.lud;
import com.bytedance.adsdk.ugeno.ycx.fby;
import com.bytedance.adsdk.ugeno.ycx.ul;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends TextView implements IAnimation, ul {
    private float dj;
    private float lt;
    private float lud;
    private fby sya;
    private float ul;
    private lud ycx;
    private float zb;

    public ycx(Context context) {
        super(context);
        this.dj = -1.0f;
        this.lt = 1.0f;
        this.ul = 0.0f;
        this.sya = new fby(this);
    }

    private void ycx(int i2, int i3) {
        CharSequence text = getText();
        if (text == null || text.length() == 0 || i3 <= 0 || i2 <= 0 || this.lud == 0.0f) {
            return;
        }
        TextPaint paint = getPaint();
        float fMax = this.lud;
        int iYcx = ycx(text, paint, i2, fMax);
        while (iYcx > i3) {
            float f = this.dj;
            if (fMax <= f) {
                break;
            }
            fMax = Math.max(fMax - 1.0f, f);
            iYcx = ycx(text, paint, i2, fMax);
        }
        "resizeText: targetSize: ".concat(String.valueOf(fMax));
        setTextSize(0, fMax);
        setLineSpacing(this.ul, this.lt);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        lud ludVar = this.ycx;
        if (ludVar != null) {
            ludVar.zb(canvas);
        }
    }

    public float getBorderRadius() {
        return this.sya.ycx();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation, com.bytedance.adsdk.ugeno.ycx.ul
    public float getRipple() {
        return this.zb;
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ul
    public float getRubIn() {
        return this.sya.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ul
    public float getShine() {
        return this.sya.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.ul
    public float getStretch() {
        return this.sya.getStretch();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lud ludVar = this.ycx;
        if (ludVar != null) {
            ludVar.ul();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lud ludVar = this.ycx;
        if (ludVar != null) {
            ludVar.fby();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        lud ludVar = this.ycx;
        if (ludVar != null) {
            ludVar.ycx(canvas, this);
            this.ycx.ycx(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        lud ludVar = this.ycx;
        if (ludVar != null) {
            ludVar.ycx(i2, i3, i4, i5);
        }
        if (z && this.dj > 0.0f) {
            ycx(((i4 - i2) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), ((i5 - i3) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        }
        super.onLayout(z, i2, i3, i4, i5);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        lud ludVar = this.ycx;
        if (ludVar == null) {
            super.onMeasure(i2, i3);
        } else {
            int[] iArrYcx = ludVar.ycx(i2, i3);
            super.onMeasure(iArrYcx[0], iArrYcx[1]);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        lud ludVar = this.ycx;
        if (ludVar != null) {
            ludVar.zb(i2, i3, i4, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        lud ludVar = this.ycx;
        if (ludVar != null) {
            ludVar.ycx(z);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        this.sya.ycx(i2);
    }

    public void setBorderRadius(float f) {
        fby fbyVar = this.sya;
        if (fbyVar != null) {
            fbyVar.ycx(f);
        }
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.lt = f2;
        this.ul = f;
    }

    public void setMinTextSize(float f) {
        this.dj = f;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f) {
        this.zb = f;
        fby fbyVar = this.sya;
        if (fbyVar != null) {
            fbyVar.zb(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        fby fbyVar = this.sya;
        if (fbyVar != null) {
            fbyVar.lud(f);
        }
    }

    public void setShine(float f) {
        fby fbyVar = this.sya;
        if (fbyVar != null) {
            fbyVar.sya(f);
        }
    }

    public void setStretch(float f) {
        fby fbyVar = this.sya;
        if (fbyVar != null) {
            fbyVar.dj(f);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        this.lud = getTextSize();
    }

    @Override // android.widget.TextView
    public void setTextSize(int i2, float f) {
        super.setTextSize(i2, f);
        this.lud = getTextSize();
    }

    public void ycx(lud ludVar) {
        this.ycx = ludVar;
    }

    private int ycx(CharSequence charSequence, TextPaint textPaint, int i2, float f) {
        TextPaint textPaint2 = new TextPaint(textPaint);
        textPaint2.setTextSize(f);
        return new StaticLayout(charSequence, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, this.lt, this.ul, true).getHeight();
    }
}
