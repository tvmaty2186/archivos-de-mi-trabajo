package com.newleaf.app.android.victor.player.media;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import defpackage.jl5;
import defpackage.rv;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ExoTextureView extends TextureView {
    public float a;
    public int b;

    public ExoTextureView(Context context) {
        super(context);
        this.a = 0.0f;
        this.b = 0;
    }

    private void setAspectRatio(float f) {
        if (this.a != f) {
            this.a = f;
            requestLayout();
        }
    }

    public final void a(int i2, int i3) {
        setAspectRatio((i2 * 1.0f) / i3);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0064 A[PHI: r2
      0x0064: PHI (r2v9 float) = (r2v7 float), (r2v10 float) binds: [B:18:0x006e, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0067 A[PHI: r2
      0x0067: PHI (r2v8 float) = (r2v7 float), (r2v10 float) binds: [B:18:0x006e, B:14:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        float f;
        super.onMeasure(i2, i3);
        if (this.a <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f2 = measuredWidth;
        float f3 = measuredHeight;
        float f4 = (f2 * 1.0f) / f3;
        float f5 = (this.a / f4) - 1.0f;
        if (Math.abs(f5) <= 0.01f) {
            return;
        }
        StringBuilder sbM = jl5.m(measuredWidth, measuredHeight, "onMeasure before screenWidth =  ", ",", ",videoAspectRatio =");
        sbM.append(this.a);
        sbM.append(",");
        sbM.append(f4);
        sbM.append(",");
        sbM.append(f5);
        sbM.append(",");
        sbM.append(this.b);
        rv.C("ExoVideoEngine", sbM.toString());
        int i4 = this.b;
        if (i4 == 0) {
            f = this.a;
            if (f5 > 0.0f) {
                measuredHeight = (int) (f2 / f);
            } else {
                measuredWidth = (int) (f3 * f);
            }
        } else if (i4 == 4) {
            f = this.a;
            if (f5 > 0.0f) {
                measuredWidth = (int) (f3 * f);
            } else {
                measuredHeight = (int) (f2 / f);
            }
        }
        rv.S("ExoVideoEngine", "onMeasure  final screenWidth =  " + measuredWidth + ",measureHeight = " + measuredHeight);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setResizeMode(int i2) {
        if (this.b != i2) {
            this.b = i2;
        }
    }

    public ExoTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0.0f;
        this.b = 0;
    }
}
