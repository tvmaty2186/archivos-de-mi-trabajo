package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pd3 extends Drawable {
    public final float a;
    public final Paint b = new Paint(1);
    public final RectF c = new RectF();
    public final Path d = new Path();
    public LinearGradient e;
    public RadialGradient f;
    public LinearGradient g;

    public pd3(float f) {
        this.a = f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        LinearGradient linearGradient = this.e;
        RectF rectF = this.c;
        Paint paint = this.b;
        if (linearGradient != null) {
            paint.setShader(linearGradient);
            float f = this.a;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        int iSave = canvas.save();
        canvas.clipPath(this.d);
        try {
            RadialGradient radialGradient = this.f;
            if (radialGradient != null) {
                paint.setShader(radialGradient);
                canvas.drawRect(rectF, paint);
            }
            LinearGradient linearGradient2 = this.g;
            if (linearGradient2 != null) {
                paint.setShader(linearGradient2);
                canvas.drawRect(rectF, paint);
            }
            canvas.restoreToCount(iSave);
            paint.setShader(null);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        RectF rectF = this.c;
        rectF.set(rect);
        Path path = this.d;
        path.reset();
        float f = this.a;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.e = new LinearGradient(rectF.centerX(), rectF.bottom, rectF.centerX(), rectF.top, new int[]{Color.parseColor("#FF2F00"), Color.parseColor("#FF6600"), Color.parseColor("#FF8624")}, new float[]{0.0f, 0.67793f, 1.0f}, tileMode);
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{Color.parseColor("#FFFFAE22"), Color.parseColor("#00FF772E")}, (float[]) null, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(rectF.width() * 0.2894f, rectF.height() * 0.2894f);
        matrix.postTranslate(rectF.centerX(), rectF.bottom);
        radialGradient.setLocalMatrix(matrix);
        this.f = radialGradient;
        this.g = new LinearGradient(rectF.centerX(), rectF.top, rectF.centerX(), (rectF.height() * 0.45f) + rectF.top, new int[]{Color.parseColor("#66FFA04D"), 0}, (float[]) null, tileMode);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.b.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
