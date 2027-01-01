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
/* JADX INFO: loaded from: classes7.dex */
public final class rh extends Drawable {
    public final /* synthetic */ int a;
    public final float b;
    public final RectF c;
    public final Paint d;
    public LinearGradient e;
    public final Object f;

    public rh(float f) {
        this.a = 0;
        this.b = f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.d = paint;
        this.c = new RectF();
        this.f = new Path();
    }

    public static LinearGradient a(Rect rect) {
        return new LinearGradient(rect.right, rect.top, (rect.width() * 0.56f) + rect.left, rect.width() + rect.top, new int[]{Color.parseColor("#780000"), Color.parseColor("#004A0000"), Color.parseColor("#00141414")}, new float[]{0.0f, 0.56f, 1.0f}, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2 = this.a;
        float f = this.b;
        Object obj = this.f;
        Paint paint = this.d;
        RectF rectF = this.c;
        switch (i2) {
            case 0:
                Path path = (Path) obj;
                canvas.getClass();
                int iWidth = getBounds().width() + getBounds().top;
                rectF.setEmpty();
                rectF.set(getBounds().left, getBounds().top, getBounds().right, iWidth);
                LinearGradient linearGradientA = this.e;
                if (linearGradientA == null) {
                    Rect bounds = getBounds();
                    bounds.getClass();
                    linearGradientA = a(bounds);
                    this.e = linearGradientA;
                }
                paint.setShader(linearGradientA);
                int iSaveLayer = canvas.saveLayer(rectF, paint);
                canvas.clipRect(getBounds());
                if (f > 0.0f) {
                    path.reset();
                    path.moveTo(rectF.left, rectF.bottom);
                    path.lineTo(rectF.left, rectF.top + f);
                    float f2 = rectF.left;
                    float f3 = rectF.top;
                    path.quadTo(f2, f3, f2 + f, f3);
                    path.lineTo(rectF.right - f, rectF.top);
                    float f4 = rectF.right;
                    float f5 = rectF.top;
                    path.quadTo(f4, f5, f4, f + f5);
                    path.lineTo(rectF.right, rectF.bottom);
                    path.close();
                    canvas.drawPath(path, paint);
                } else {
                    canvas.drawRect(rectF, paint);
                }
                canvas.restoreToCount(iSaveLayer);
                paint.setShader(null);
                break;
            default:
                canvas.getClass();
                rectF.set(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
                Shader shader = this.e;
                if (shader == null) {
                    int iWidth2 = getBounds().width();
                    Integer numValueOf = Integer.valueOf(iWidth2);
                    if (iWidth2 <= 0) {
                        numValueOf = null;
                    }
                    LinearGradient linearGradient = new LinearGradient(getBounds().left, getBounds().top, getBounds().left, getBounds().top + (numValueOf != null ? numValueOf.intValue() : getBounds().height()), (int[]) obj, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    this.e = linearGradient;
                    shader = linearGradient;
                }
                paint.setShader(shader);
                canvas.drawRoundRect(rectF, f, f, paint);
                paint.setShader(null);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i2 = this.a;
        rect.getClass();
        switch (i2) {
            case 0:
                super.onBoundsChange(rect);
                this.e = a(rect);
                break;
            default:
                super.onBoundsChange(rect);
                this.e = null;
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        switch (this.a) {
            case 0:
                this.d.setAlpha(i2);
                invalidateSelf();
                break;
            default:
                this.d.setAlpha(i2);
                invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                this.d.setColorFilter(colorFilter);
                invalidateSelf();
                break;
            default:
                this.d.setColorFilter(colorFilter);
                invalidateSelf();
                break;
        }
    }

    public rh(int[] iArr, float f) {
        this.a = 1;
        this.f = iArr;
        this.b = f;
        this.c = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.d = paint;
    }
}
