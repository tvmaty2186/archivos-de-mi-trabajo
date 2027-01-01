package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wie extends View {
    private Drawable dj;
    private float lt;
    private Drawable lud;
    private int sya;
    private final Path ycx;
    private final boolean zb;

    public wie(Context context, boolean z) {
        super(context);
        this.ycx = new Path();
        this.zb = z;
        ycx();
    }

    private void zb() {
        int width = getWidth();
        int height = getHeight();
        if (this.lt <= 0.0f || width <= 0 || height <= 0) {
            return;
        }
        this.ycx.reset();
        this.ycx.addRect(new RectF(0.0f, 0.0f, width * this.lt, height), Path.Direction.CCW);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.sya <= 0) {
            return;
        }
        int iSave = canvas.save();
        for (int i2 = 0; i2 < 5; i2++) {
            this.dj.draw(canvas);
            canvas.translate(this.sya, 0.0f);
        }
        canvas.restoreToCount(iSave);
        canvas.clipPath(this.ycx);
        for (int i3 = 0; i3 < 5; i3++) {
            this.lud.draw(canvas);
            canvas.translate(this.sya, 0.0f);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.sya * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.sya, 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        zb();
    }

    public void ycx(double d, int i2) {
        int iYcx = (int) dc.ycx(getContext(), i2, false);
        this.sya = iYcx;
        this.dj.setBounds(0, 0, iYcx, iYcx);
        Drawable drawable = this.lud;
        int i3 = this.sya;
        drawable.setBounds(0, 0, i3, i3);
        this.lt = ((float) d) / 5.0f;
        zb();
        requestLayout();
    }

    public wie(Context context) {
        this(context, false);
    }

    private void ycx() {
        Context context = getContext();
        this.dj = wwx.sya(context, this.zb ? "tt_star_thick_dark" : "tt_star_thick");
        this.lud = wwx.sya(context, "tt_star");
    }
}
