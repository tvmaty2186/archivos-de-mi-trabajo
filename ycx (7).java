package com.bytedance.sdk.openadsdk.sya;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.sdk.openadsdk.core.lt.fby {
    private int dj;
    private boolean sya;
    private Paint ycx;
    private float zb;

    public ycx(Context context) {
        super(context);
        ycx();
    }

    private void ycx(String str, int i2) {
        if (!this.sya && i2 > 0) {
            float textSize = getTextSize();
            this.ycx.set(getPaint());
            int paddingLeft = (i2 - getPaddingLeft()) - getPaddingRight();
            float fYcx = ycx(textSize, str);
            while (fYcx > paddingLeft) {
                textSize -= 1.0f;
                this.ycx.setTextSize(textSize);
                if (textSize <= this.zb) {
                    break;
                } else {
                    fYcx = ycx(textSize, str);
                }
            }
            setTextSize(0, textSize);
            this.sya = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ycx(getText().toString(), getWidth());
    }

    @Override // com.bytedance.sdk.openadsdk.core.lt.fby, android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.dj = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.dj);
        } else {
            layoutParams.height = this.dj;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lt.fby, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i2 = this.dj;
        if (i2 == 0 || layoutParams == null) {
            return;
        }
        layoutParams.height = i2;
    }

    public void setMinTextSize(float f) {
        if (f <= 0.0f) {
            return;
        }
        this.zb = f;
    }

    private void ycx() {
        this.zb = dc.ycx(getContext(), 8.0f);
        this.ycx = new Paint();
    }

    private float ycx(float f, String str) {
        this.ycx.setTextSize(f);
        return this.ycx.measureText(str);
    }
}
