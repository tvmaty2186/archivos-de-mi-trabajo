package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m71 extends Drawable implements Animatable {
    public static final LinearInterpolator g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final gk3 f3618h = new gk3(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3619i = {-16777216};
    public final j71 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public m71(Context context) {
        context.getClass();
        this.c = context.getResources();
        j71 j71Var = new j71();
        this.a = j71Var;
        j71Var.f3377i = f3619i;
        int i2 = 0;
        j71Var.a(0);
        j71Var.f3376h = 2.5f;
        j71Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new h71(this, j71Var, i2));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(g);
        valueAnimatorOfFloat.addListener(new i71(this, j71Var, i2));
        this.d = valueAnimatorOfFloat;
    }

    public static void d(float f, j71 j71Var) {
        if (f <= 0.75f) {
            j71Var.u = j71Var.f3377i[j71Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = j71Var.f3377i;
        int i2 = j71Var.j;
        int i3 = iArr[i2];
        int i4 = iArr[(i2 + 1) % iArr.length];
        int i5 = (i3 >> 24) & 255;
        int i6 = (i3 >> 16) & 255;
        int i7 = (i3 >> 8) & 255;
        int i8 = i3 & 255;
        j71Var.u = ((i5 + ((int) ((((i4 >> 24) & 255) - i5) * f2))) << 24) | ((i6 + ((int) ((((i4 >> 16) & 255) - i6) * f2))) << 16) | ((i7 + ((int) ((((i4 >> 8) & 255) - i7) * f2))) << 8) | (i8 + ((int) (f2 * ((i4 & 255) - i8))));
    }

    public final void a(float f, j71 j71Var, boolean z) {
        float interpolation;
        if (this.f) {
            d(f, j71Var);
            float fFloor = (float) (Math.floor(j71Var.m / 0.8f) + 1.0d);
            float f2 = j71Var.k;
            float f3 = j71Var.l;
            j71Var.e = (((f3 - 0.01f) - f2) * f) + f2;
            j71Var.f = f3;
            float f4 = j71Var.m;
            j71Var.g = y02.a(fFloor, f4, f, f4);
            return;
        }
        if (f != 1.0f || z) {
            float f5 = j71Var.m;
            float interpolation2 = j71Var.k;
            gk3 gk3Var = f3618h;
            if (f < 0.5f) {
                interpolation = (gk3Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation2;
            } else {
                float f6 = interpolation2 + 0.79f;
                interpolation2 = f6 - (((1.0f - gk3Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation = f6;
            }
            float f7 = (0.20999998f * f) + f5;
            float f8 = (f + this.e) * 216.0f;
            j71Var.e = interpolation2;
            j71Var.f = interpolation;
            j71Var.g = f7;
            this.b = f8;
        }
    }

    public final void b(float f, float f2, float f3, float f4) {
        float f5 = this.c.getDisplayMetrics().density;
        float f6 = f2 * f5;
        j71 j71Var = this.a;
        j71Var.f3376h = f6;
        j71Var.b.setStrokeWidth(f6);
        j71Var.q = f * f5;
        j71Var.a(0);
        j71Var.r = (int) (f3 * f5);
        j71Var.s = (int) (f4 * f5);
    }

    public final void c(int i2) {
        if (i2 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        j71 j71Var = this.a;
        Paint paint = j71Var.b;
        RectF rectF = j71Var.a;
        float f = j71Var.q;
        float fMin = (j71Var.f3376h / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((j71Var.r * j71Var.p) / 2.0f, j71Var.f3376h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = j71Var.e;
        float f3 = j71Var.g;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((j71Var.f + f3) * 360.0f) - f4;
        paint.setColor(j71Var.u);
        paint.setAlpha(j71Var.t);
        float f6 = j71Var.f3376h / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, j71Var.d);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, paint);
        Paint paint2 = j71Var.c;
        if (j71Var.n) {
            Path path = j71Var.o;
            if (path == null) {
                Path path2 = new Path();
                j71Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (j71Var.r * j71Var.p) / 2.0f;
            j71Var.o.moveTo(0.0f, 0.0f);
            j71Var.o.lineTo(j71Var.r * j71Var.p, 0.0f);
            Path path3 = j71Var.o;
            float f9 = j71Var.r;
            float f10 = j71Var.p;
            path3.lineTo((f9 * f10) / 2.0f, j71Var.s * f10);
            j71Var.o.offset((rectF.centerX() + fMin2) - f8, (j71Var.f3376h / 2.0f) + rectF.centerY());
            j71Var.o.close();
            paint2.setColor(j71Var.u);
            paint2.setAlpha(j71Var.t);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(j71Var.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.a.t = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.d;
        valueAnimator.cancel();
        j71 j71Var = this.a;
        float f = j71Var.e;
        j71Var.k = f;
        float f2 = j71Var.f;
        j71Var.l = f2;
        j71Var.m = j71Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        j71Var.a(0);
        j71Var.k = 0.0f;
        j71Var.l = 0.0f;
        j71Var.m = 0.0f;
        j71Var.e = 0.0f;
        j71Var.f = 0.0f;
        j71Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        j71 j71Var = this.a;
        if (j71Var.n) {
            j71Var.n = false;
        }
        j71Var.a(0);
        j71Var.k = 0.0f;
        j71Var.l = 0.0f;
        j71Var.m = 0.0f;
        j71Var.e = 0.0f;
        j71Var.f = 0.0f;
        j71Var.g = 0.0f;
        invalidateSelf();
    }
}
