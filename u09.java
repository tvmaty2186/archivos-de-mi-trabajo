package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u09 extends Drawable implements r09 {
    public final int k;
    public final float[] a = new float[8];
    public final float[] b = new float[8];
    public final Paint c = new Paint(1);
    public boolean d = false;
    public float e = 0.0f;
    public float f = 0.0f;
    public int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4243h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f4244i = new Path();
    public final Path j = new Path();
    public final RectF l = new RectF();
    public int m = 255;

    public u09(int i2) {
        this.k = 0;
        if (this.k != i2) {
            this.k = i2;
            invalidateSelf();
        }
    }

    @Override // defpackage.r09
    public final void a(boolean z) {
        this.d = z;
        b();
        invalidateSelf();
    }

    public final void b() {
        float[] fArr;
        Path path = this.f4244i;
        path.reset();
        Path path2 = this.j;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.l;
        rectF.set(bounds);
        float f = this.e / 2.0f;
        rectF.inset(f, f);
        boolean z = this.d;
        float[] fArr2 = this.a;
        if (z) {
            path2.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i2 = 0;
            while (true) {
                fArr = this.b;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = (fArr2[i2] + this.f) - (this.e / 2.0f);
                i2++;
            }
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        float f2 = (-this.e) / 2.0f;
        rectF.inset(f2, f2);
        float f3 = this.f + 0.0f;
        rectF.inset(f3, f3);
        if (this.d) {
            path.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, fArr2, Path.Direction.CW);
        }
        float f4 = -f3;
        rectF.inset(f4, f4);
    }

    @Override // defpackage.r09
    public final void c(float f, int i2) {
        if (this.g != i2) {
            this.g = i2;
            invalidateSelf();
        }
        if (this.e != f) {
            this.e = f;
            b();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iD = ofa.D(this.k, this.m);
        Paint paint = this.c;
        paint.setColor(iD);
        paint.setStyle(Paint.Style.FILL);
        paint.setFilterBitmap(this.f4243h);
        canvas.drawPath(this.f4244i, paint);
        if (this.e != 0.0f) {
            paint.setColor(ofa.D(this.g, this.m));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.e);
            canvas.drawPath(this.j, paint);
        }
    }

    @Override // defpackage.r09
    public final void e(float f) {
        if (this.f != f) {
            this.f = f;
            b();
            invalidateSelf();
        }
    }

    @Override // defpackage.r09
    public final void f() {
        Arrays.fill(this.a, 0.0f);
        b();
        invalidateSelf();
    }

    @Override // defpackage.r09
    public final void g(boolean z) {
        if (this.f4243h != z) {
            this.f4243h = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int iD = ofa.D(this.k, this.m) >>> 24;
        if (iD != 0) {
            return iD != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        if (i2 != this.m) {
            this.m = i2;
            invalidateSelf();
        }
    }

    @Override // defpackage.r09
    public final void t(float[] fArr) {
        float[] fArr2 = this.a;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
        } else {
            gf8.i("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        b();
        invalidateSelf();
    }

    @Override // defpackage.r09
    public final void h() {
    }

    @Override // defpackage.r09
    public final void s() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
