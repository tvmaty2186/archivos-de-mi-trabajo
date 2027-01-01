package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.RoundedCornersDrawable$Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c19 extends zx3 implements r09 {
    public final RoundedCornersDrawable$Type d;
    public final RectF e;
    public final float[] f;
    public final float[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f396i;
    public float j;
    public int k;
    public int l;
    public float m;
    public boolean n;
    public final Path o;
    public final Path p;
    public final RectF q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c19(Drawable drawable) {
        super(drawable);
        drawable.getClass();
        this.d = RoundedCornersDrawable$Type.OVERLAY_COLOR;
        this.e = new RectF();
        this.f = new float[8];
        this.g = new float[8];
        this.f395h = new Paint(1);
        this.f396i = false;
        this.j = 0.0f;
        this.k = 0;
        this.l = 0;
        this.m = 0.0f;
        this.n = false;
        this.o = new Path();
        this.p = new Path();
        this.q = new RectF();
    }

    @Override // defpackage.r09
    public final void a(boolean z) {
        this.f396i = z;
        w();
        invalidateSelf();
    }

    @Override // defpackage.r09
    public final void c(float f, int i2) {
        this.k = i2;
        this.j = f;
        w();
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        Rect bounds = getBounds();
        RectF rectF = this.e;
        rectF.set(bounds);
        int i2 = b19.a[this.d.ordinal()];
        Path path = this.o;
        Paint paint = this.f395h;
        if (i2 == 1) {
            canvas2 = canvas;
            int iSave = canvas2.save();
            canvas2.clipPath(path);
            super.draw(canvas2);
            canvas2.restoreToCount(iSave);
        } else if (i2 != 2) {
            canvas2 = canvas;
        } else {
            super.draw(canvas);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.l);
            paint.setStrokeWidth(0.0f);
            paint.setFilterBitmap(this.n);
            path.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(path, paint);
            if (this.f396i) {
                float fWidth = ((rectF.width() - rectF.height()) + this.j) / 2.0f;
                float fHeight = ((rectF.height() - rectF.width()) + this.j) / 2.0f;
                if (fWidth > 0.0f) {
                    float f = rectF.left;
                    canvas2 = canvas;
                    canvas2.drawRect(f, rectF.top, f + fWidth, rectF.bottom, paint);
                    float f2 = rectF.right;
                    canvas2.drawRect(f2 - fWidth, rectF.top, f2, rectF.bottom, paint);
                } else {
                    canvas2 = canvas;
                }
                if (fHeight > 0.0f) {
                    float f3 = rectF.left;
                    float f4 = rectF.top;
                    canvas2.drawRect(f3, f4, rectF.right, f4 + fHeight, paint);
                    float f5 = rectF.left;
                    float f6 = rectF.bottom;
                    canvas2.drawRect(f5, f6 - fHeight, rectF.right, f6, paint);
                }
            } else {
                canvas2 = canvas;
            }
        }
        if (this.k != 0) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(this.k);
            paint.setStrokeWidth(this.j);
            path.setFillType(Path.FillType.EVEN_ODD);
            canvas2.drawPath(this.p, paint);
        }
    }

    @Override // defpackage.r09
    public final void e(float f) {
        this.m = f;
        w();
        invalidateSelf();
    }

    @Override // defpackage.r09
    public final void f() {
        Arrays.fill(this.f, 0.0f);
        w();
        invalidateSelf();
    }

    @Override // defpackage.r09
    public final void g(boolean z) {
        if (this.n != z) {
            this.n = z;
            invalidateSelf();
        }
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        w();
    }

    @Override // defpackage.r09
    public final void s() {
        w();
        invalidateSelf();
    }

    @Override // defpackage.r09
    public final void t(float[] fArr) {
        float[] fArr2 = this.f;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
        } else {
            gf8.i("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        w();
        invalidateSelf();
    }

    public final void w() {
        float[] fArr;
        Path path = this.o;
        path.reset();
        Path path2 = this.p;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.q;
        rectF.set(bounds);
        float f = this.m;
        rectF.inset(f, f);
        if (this.d == RoundedCornersDrawable$Type.OVERLAY_COLOR) {
            path.addRect(rectF, Path.Direction.CW);
        }
        boolean z = this.f396i;
        float[] fArr2 = this.f;
        if (z) {
            path.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, fArr2, Path.Direction.CW);
        }
        float f2 = this.m;
        rectF.inset(-f2, -f2);
        float f3 = this.j;
        rectF.inset(f3 / 2.0f, f3 / 2.0f);
        if (this.f396i) {
            path2.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i2 = 0;
            while (true) {
                fArr = this.g;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = (fArr2[i2] + this.m) - (this.j / 2.0f);
                i2++;
            }
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        float f4 = this.j;
        rectF.inset((-f4) / 2.0f, (-f4) / 2.0f);
    }

    @Override // defpackage.r09
    public final void h() {
    }
}
