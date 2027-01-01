package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
public final class djb extends Drawable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f2625i = {Color.parseColor("#CCFFE9D6"), Color.parseColor("#66FFE9D6"), Color.parseColor("#CCFFE9D6")};
    public static final int[] j = {Color.parseColor("#45FFE9D6"), Color.parseColor("#FFE9D6")};
    public final Context a;
    public final int[] b;
    public final int c;
    public final int d;
    public final Paint e;
    public final Paint f;
    public LinearGradient g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f2626h;

    public djb(Context context, int[] iArr, int i2, int i3) {
        context.getClass();
        iArr.getClass();
        this.a = context;
        this.b = iArr;
        this.c = i2;
        this.d = i3;
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(goa.e(2.0f));
        this.e = paint;
        this.f = new Paint(1);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        canvas.getClass();
        Rect bounds = getBounds();
        bounds.getClass();
        if (this.g == null) {
            Rect bounds2 = getBounds();
            bounds2.getClass();
            float f = (bounds2.right - bounds2.left) / 2.0f;
            this.g = new LinearGradient(f, 0.0f, f, bounds2.bottom, this.b, (float[]) null, Shader.TileMode.MIRROR);
        }
        LinearGradient linearGradient = this.g;
        Paint paint = this.e;
        if (linearGradient != null) {
            paint.setShader(linearGradient);
        }
        try {
            if (this.f2626h == null) {
                this.f2626h = BitmapFactory.decodeResource(this.a.getResources(), this.c);
            }
            bitmap = this.f2626h;
        } catch (Exception e) {
            e.printStackTrace();
            bitmap = null;
        }
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), bounds, this.f);
        }
        RectF rectF = new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom);
        float f2 = this.d;
        canvas.drawRoundRect(rectF, goa.g(f2), goa.g(f2), paint);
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
