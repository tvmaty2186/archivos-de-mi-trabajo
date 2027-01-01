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
/* JADX INFO: loaded from: classes3.dex */
public final class z36 extends Drawable {
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;
    public final RectF f = new RectF();
    public int g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f4690i;
    public final Paint j;

    public z36(int i2, int i3, float f, float f2, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = f;
        this.e = f2;
        this.f4689h = ce1.e(i4, 0);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i2);
        this.f4690i = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f2);
        this.j = paint2;
    }

    public final void a(Canvas canvas, float f) {
        int i2 = this.g;
        Paint paint = this.j;
        paint.setAlpha(i2);
        RectF rectF = this.f;
        float f2 = rectF.left;
        paint.setShader(new LinearGradient(f2, rectF.top, (rectF.width() * 0.08017493f) + f2, rectF.bottom, this.c, this.f4689h, Shader.TileMode.CLAMP));
        canvas.drawRoundRect(rectF, f, f, paint);
    }

    public final void b(Canvas canvas, float f) {
        int i2 = this.g;
        Paint paint = this.j;
        paint.setAlpha(i2);
        RectF rectF = this.f;
        paint.setShader(new LinearGradient(rectF.right, rectF.bottom, rectF.left + (rectF.width() * 0.9f), rectF.top, this.c, this.f4689h, Shader.TileMode.CLAMP));
        canvas.drawRoundRect(rectF, f, f, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RectF rectF = this.f;
        Paint paint = this.j;
        canvas.getClass();
        try {
            if (rectF.isEmpty()) {
                return;
            }
            float f = this.d;
            float f2 = f - (this.e / 2.0f);
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            canvas.drawRoundRect(rectF, f, f, this.f4690i);
            paint.setShader(null);
            int i2 = this.b;
            paint.setColor(ce1.e(i2, (Color.alpha(i2) * this.g) / 255));
            canvas.drawRoundRect(rectF, f2, f2, paint);
            a(canvas, f2);
            b(canvas, f2);
            paint.setShader(null);
        } catch (Exception e) {
            e.printStackTrace();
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
        float f = this.e / 2.0f;
        RectF rectF = this.f;
        rectF.set(rect);
        rectF.inset(f, f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.g = jg8.d(i2, 0, 255);
        int i3 = this.a;
        this.f4690i.setColor(ce1.e(i3, (Color.alpha(i3) * this.g) / 255));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f4690i.setColorFilter(colorFilter);
        this.j.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
