package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l71 extends Drawable implements Animatable {
    public static final LinearInterpolator f = new LinearInterpolator();
    public static final fn6 g = new fn6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f3543h = {-16777216};
    public final k71 a;
    public float b;
    public final ValueAnimator c;
    public float d;
    public boolean e;

    public l71(Context context) {
        context.getResources();
        k71 k71Var = new k71();
        this.a = k71Var;
        int[] iArr = f3543h;
        k71Var.f3462h = iArr;
        k71Var.f3463i = 0;
        k71Var.o = iArr[0];
        k71Var.g = 2.5f;
        k71Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        int i2 = 1;
        valueAnimatorOfFloat.addUpdateListener(new h71(this, k71Var, i2));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f);
        valueAnimatorOfFloat.addListener(new i71(this, k71Var, i2));
        this.c = valueAnimatorOfFloat;
    }

    public static void a(l71 l71Var, float f2, k71 k71Var, boolean z) {
        float interpolation;
        if (l71Var.e) {
            b(f2, k71Var);
            float fFloor = (float) (Math.floor(k71Var.l / 0.8f) + 1.0d);
            float f3 = k71Var.j;
            float f4 = k71Var.k;
            k71Var.d = (((f4 - 0.01f) - f3) * f2) + f3;
            k71Var.e = f4;
            float f5 = k71Var.l;
            k71Var.f = y02.a(fFloor, f5, f2, f5);
            return;
        }
        if (f2 != 1.0f || z) {
            float f6 = k71Var.l;
            float interpolation2 = k71Var.j;
            fn6 fn6Var = g;
            if (f2 < 0.5f) {
                interpolation = (fn6Var.getInterpolation(f2 / 0.5f) * 0.79f) + interpolation2 + 0.01f;
            } else {
                float f7 = interpolation2 + 0.79f;
                interpolation2 = f7 - (((1.0f - fn6Var.getInterpolation((f2 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation = f7;
            }
            float f8 = (0.20999998f * f2) + f6;
            float f9 = (f2 + l71Var.d) * 216.0f;
            k71Var.d = interpolation2;
            k71Var.e = interpolation;
            k71Var.f = f8;
            l71Var.b = f9;
        }
    }

    public static void b(float f2, k71 k71Var) {
        if (f2 <= 0.75f) {
            k71Var.o = k71Var.f3462h[k71Var.f3463i];
            return;
        }
        float f3 = (f2 - 0.75f) / 0.25f;
        int[] iArr = k71Var.f3462h;
        int i2 = k71Var.f3463i;
        int i3 = iArr[i2];
        int i4 = iArr[(i2 + 1) % iArr.length];
        int i5 = (i3 >> 24) & 255;
        int i6 = (i3 >> 16) & 255;
        int i7 = (i3 >> 8) & 255;
        int i8 = i3 & 255;
        k71Var.o = ((i5 + ((int) ((((i4 >> 24) & 255) - i5) * f3))) << 24) | ((i6 + ((int) ((((i4 >> 16) & 255) - i6) * f3))) << 16) | ((i7 + ((int) ((((i4 >> 8) & 255) - i7) * f3))) << 8) | (i8 + ((int) (f3 * ((i4 & 255) - i8))));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        k71 k71Var = this.a;
        Paint paint = k71Var.b;
        RectF rectF = k71Var.a;
        float f2 = k71Var.m;
        float fMin = (k71Var.g / 2.0f) + f2;
        if (f2 <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - (k71Var.g / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f3 = k71Var.d;
        float f4 = k71Var.f;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((k71Var.e + f4) * 360.0f) - f5;
        paint.setColor(k71Var.o);
        paint.setAlpha(k71Var.n);
        float f7 = k71Var.g / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, k71Var.c);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.n;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.a.n = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.c;
        valueAnimator.cancel();
        k71 k71Var = this.a;
        float f2 = k71Var.d;
        k71Var.j = f2;
        float f3 = k71Var.e;
        k71Var.k = f3;
        k71Var.l = k71Var.f;
        if (f3 != f2) {
            this.e = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        k71Var.f3463i = 0;
        k71Var.o = k71Var.f3462h[0];
        k71Var.j = 0.0f;
        k71Var.k = 0.0f;
        k71Var.l = 0.0f;
        k71Var.d = 0.0f;
        k71Var.e = 0.0f;
        k71Var.f = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.c.cancel();
        this.b = 0.0f;
        k71 k71Var = this.a;
        k71Var.f3463i = 0;
        k71Var.o = k71Var.f3462h[0];
        k71Var.j = 0.0f;
        k71Var.k = 0.0f;
        k71Var.l = 0.0f;
        k71Var.d = 0.0f;
        k71Var.e = 0.0f;
        k71Var.f = 0.0f;
        invalidateSelf();
    }
}
