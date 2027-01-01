package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends zb {
    private final Bitmap sya;
    private final Rect zb = new Rect();
    private final Paint dj = new Paint(1);

    public ycx(Bitmap bitmap, zb zbVar) {
        this.sya = bitmap;
        if (zbVar != null) {
            this.ycx = zbVar.ycx;
        }
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iHeight = rect.height();
        int iWidth = rect.width();
        int width = this.sya.getWidth();
        int height = this.sya.getHeight();
        this.zb.set(0, 0, width, height);
        if (height >= iHeight && width >= iWidth) {
            if (width > iWidth) {
                Rect rect2 = this.zb;
                int i2 = (width - iWidth) / 2;
                rect2.left = i2;
                rect2.right = i2 + iWidth;
            }
            if (height > iHeight) {
                Rect rect3 = this.zb;
                int i3 = (height - iHeight) / 2;
                rect3.top = i3;
                rect3.bottom = i3 + iHeight;
                return;
            }
            return;
        }
        float f = iHeight;
        float f2 = f * 1.0f;
        float f3 = height;
        float f4 = f2 / f3;
        float f5 = iWidth;
        float f6 = 1.0f * f5;
        float f7 = width;
        float fMax = Math.max(f4, f6 / f7);
        Rect rect4 = this.zb;
        if (fMax > f4) {
            int i4 = (int) ((f2 / f5) * f7);
            int i5 = (height - i4) / 2;
            rect4.top = i5;
            rect4.bottom = i5 + i4;
            return;
        }
        int i6 = (int) ((f6 / f) * f3);
        int i7 = (width - i6) / 2;
        rect4.left = i7;
        rect4.right = i7 + i6;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zb
    public void ycx(Canvas canvas) {
        canvas.drawBitmap(this.sya, this.zb, getBounds(), this.dj);
    }
}
