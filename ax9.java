package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ax9 extends Drawable {
    public final int[] a = {Color.parseColor("#26FFFFFF"), Color.parseColor("#1AFFD7B1")};
    public final int[] b = {Color.parseColor("#00000000"), Color.parseColor("#29FF7697")};
    public final Paint c;
    public final Paint d;
    public LinearGradient e;
    public final Paint f;
    public LinearGradient g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f307i;
    public final float j;

    public ax9() {
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#1A3D0004"));
        this.c = paint;
        this.d = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(z69.b(1.0f));
        this.f = paint2;
        this.f306h = new Path();
        this.f307i = new RectF();
        this.j = z69.b(8.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        if (this.e == null) {
            Rect bounds2 = getBounds();
            bounds2.getClass();
            float f = (bounds2.right - bounds2.left) / 2.0f;
            this.e = new LinearGradient(f, 0.0f, f, bounds2.bottom, this.b, (float[]) null, Shader.TileMode.MIRROR);
        }
        LinearGradient linearGradient = this.e;
        Paint paint = this.d;
        if (linearGradient != null) {
            paint.setShader(linearGradient);
        }
        if (this.g == null) {
            Rect bounds3 = getBounds();
            bounds3.getClass();
            float f2 = (bounds3.right - bounds3.left) / 2.0f;
            this.g = new LinearGradient(f2, 0.0f, f2, bounds3.bottom, this.a, (float[]) null, Shader.TileMode.MIRROR);
        }
        LinearGradient linearGradient2 = this.g;
        Paint paint2 = this.f;
        if (linearGradient2 != null) {
            paint2.setShader(linearGradient2);
        }
        RectF rectF = new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom);
        Paint paint3 = this.c;
        float f3 = this.j;
        canvas.drawRoundRect(rectF, f3, f3, paint3);
        canvas.drawRoundRect(new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom), f3, f3, paint);
        RectF rectF2 = this.f307i;
        rectF2.set(bounds);
        Path.Direction direction = Path.Direction.CCW;
        Path path = this.f306h;
        path.addRoundRect(rectF2, f3, f3, direction);
        canvas.drawPath(path, paint2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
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
