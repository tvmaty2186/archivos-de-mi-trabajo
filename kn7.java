package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kn7 extends Drawable {
    public static final int[] f = {Color.parseColor("#FFFFAB66"), Color.parseColor("#000D0000"), Color.parseColor("#99FFAB66")};
    public static final float[] g = {0.0f, 0.5f, 1.0f};
    public final RectF a = new RectF();
    public final float b;
    public final float c;
    public final Paint d;
    public LinearGradient e;

    public kn7() {
        float fG = goa.g(0.5f);
        this.b = fG;
        this.c = goa.g(4.0f);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fG);
        this.d = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (getBounds().isEmpty()) {
            return;
        }
        LinearGradient linearGradient = this.e;
        Paint paint = this.d;
        paint.setShader(linearGradient);
        float f2 = this.b / 2.0f;
        float f3 = getBounds().left + f2;
        float f4 = getBounds().top + f2;
        float f5 = getBounds().right - f2;
        float f6 = getBounds().bottom - f2;
        RectF rectF = this.a;
        rectF.set(f3, f4, f5, f6);
        float f7 = this.c;
        canvas.drawRoundRect(rectF, f7, f7, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.e = new LinearGradient(rect.left, rect.top, rect.right, rect.bottom, f, g, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.d.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
