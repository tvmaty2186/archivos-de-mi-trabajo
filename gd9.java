package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gd9 extends Drawable {
    public final int[] a;
    public final RectF b = new RectF();
    public final Paint c;
    public LinearGradient d;

    public gd9(int[] iArr) {
        this.a = iArr;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.c = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        float f = getBounds().left;
        float f2 = getBounds().top;
        float f3 = getBounds().right;
        float f4 = getBounds().bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        Shader shader = this.d;
        if (shader == null) {
            float f5 = getBounds().right;
            float f6 = getBounds().top;
            float f7 = getBounds().left;
            LinearGradient linearGradient = new LinearGradient(f5, f6, (getBounds().width() * 0.56f) + f7, getBounds().top + getBounds().width(), this.a, new float[]{0.0f, 0.2f, 0.6f}, Shader.TileMode.CLAMP);
            this.d = linearGradient;
            shader = linearGradient;
        }
        Paint paint = this.c;
        int iSaveLayer = canvas.saveLayer(rectF, paint);
        paint.setShader(shader);
        canvas.drawRect(rectF, paint);
        paint.setShader(null);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.d = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }
}
