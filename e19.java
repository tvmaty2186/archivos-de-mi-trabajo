package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e19 extends Drawable implements r09, oia {
    public final Drawable a;
    public boolean b = false;
    public boolean c = false;
    public float d = 0.0f;
    public final Path e = new Path();
    public boolean f = true;
    public int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f2656h = new Path();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f2657i = new float[8];
    public final float[] j = new float[8];
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    public final RectF m = new RectF();
    public final RectF n = new RectF();
    public final Matrix o = new Matrix();
    public final Matrix p = new Matrix();
    public final Matrix q = new Matrix();
    public final Matrix r = new Matrix();
    public final Matrix s = new Matrix();
    public final Matrix t = new Matrix();
    public float u = 0.0f;
    public boolean v = false;
    public boolean w = true;
    public pia x;

    public e19(Drawable drawable) {
        this.a = drawable;
    }

    @Override // defpackage.r09
    public final void a(boolean z) {
        this.b = z;
        this.w = true;
        invalidateSelf();
    }

    public final void b() {
        float[] fArr;
        if (this.w) {
            Path path = this.f2656h;
            path.reset();
            float f = this.d / 2.0f;
            RectF rectF = this.k;
            rectF.inset(f, f);
            boolean z = this.b;
            float[] fArr2 = this.f2657i;
            if (z) {
                path.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i2 = 0;
                while (true) {
                    fArr = this.j;
                    if (i2 >= fArr.length) {
                        break;
                    }
                    fArr[i2] = (fArr2[i2] + this.u) - (this.d / 2.0f);
                    i2++;
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
            }
            float f2 = (-this.d) / 2.0f;
            rectF.inset(f2, f2);
            Path path2 = this.e;
            path2.reset();
            float f3 = this.u + 0.0f;
            rectF.inset(f3, f3);
            if (this.b) {
                path2.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
            } else {
                path2.addRoundRect(rectF, fArr2, Path.Direction.CW);
            }
            float f4 = -f3;
            rectF.inset(f4, f4);
            path2.setFillType(Path.FillType.WINDING);
            this.w = false;
        }
    }

    @Override // defpackage.r09
    public final void c(float f, int i2) {
        if (this.g == i2 && this.d == f) {
            return;
        }
        this.g = i2;
        this.d = f;
        this.w = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void clearColorFilter() {
        this.a.clearColorFilter();
    }

    public void d() {
        pia piaVar = this.x;
        RectF rectF = this.k;
        Matrix matrix = this.q;
        if (piaVar != null) {
            piaVar.k(matrix);
            this.x.i(rectF);
        } else {
            matrix.reset();
            rectF.set(getBounds());
        }
        Drawable drawable = this.a;
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF2 = this.m;
        rectF2.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        Rect bounds = drawable.getBounds();
        RectF rectF3 = this.n;
        rectF3.set(bounds);
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        Matrix matrix2 = this.o;
        matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
        Matrix matrix3 = this.r;
        boolean zEquals = matrix.equals(matrix3);
        Matrix matrix4 = this.p;
        if (!zEquals || !matrix2.equals(matrix4)) {
            this.f = true;
            matrix.invert(this.s);
            Matrix matrix5 = this.t;
            matrix5.set(matrix);
            matrix5.preConcat(matrix2);
            matrix3.set(matrix);
            matrix4.set(matrix2);
        }
        RectF rectF4 = this.l;
        if (rectF.equals(rectF4)) {
            return;
        }
        this.w = true;
        rectF4.set(rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        w34.y();
        this.a.draw(canvas);
        w34.y();
    }

    @Override // defpackage.r09
    public final void e(float f) {
        if (this.u != f) {
            this.u = f;
            this.w = true;
            invalidateSelf();
        }
    }

    @Override // defpackage.r09
    public final void f() {
        Arrays.fill(this.f2657i, 0.0f);
        this.c = false;
        this.w = true;
        invalidateSelf();
    }

    @Override // defpackage.r09
    public final void g(boolean z) {
        if (this.v != z) {
            this.v = z;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.a.getOpacity();
    }

    @Override // defpackage.oia
    public final void n(pia piaVar) {
        this.x = piaVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.a.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(int i2, PorterDuff.Mode mode) {
        this.a.setColorFilter(i2, mode);
    }

    @Override // defpackage.r09
    public final void t(float[] fArr) {
        float[] fArr2 = this.f2657i;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
            this.c = false;
        } else {
            gf8.i("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
            this.c = false;
            for (int i2 = 0; i2 < 8; i2++) {
                this.c |= fArr[i2] > 0.0f;
            }
        }
        this.w = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }

    @Override // defpackage.r09
    public void h() {
    }

    @Override // defpackage.r09
    public final void s() {
    }
}
