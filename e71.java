package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class e71 extends r13 {
    public float b;
    public float c;
    public float d;
    public boolean e;
    public float f;

    @Override // defpackage.r13
    public final void a(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        float fWidth = rect.width() / i();
        float fHeight = rect.height() / i();
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.a;
        float f2 = (circularProgressIndicatorSpec.f1050h / 2.0f) + circularProgressIndicatorSpec.f1051i;
        canvas.translate((f2 * fWidth) + rect.left, (f2 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (circularProgressIndicatorSpec.j != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        int i2 = circularProgressIndicatorSpec.a;
        int i3 = i2 / 2;
        int i4 = circularProgressIndicatorSpec.b;
        this.e = i3 <= i4;
        this.b = i2 * f;
        this.c = Math.min(i2 / 2, i4) * f;
        int i5 = circularProgressIndicatorSpec.f1050h;
        int i6 = circularProgressIndicatorSpec.a;
        float f4 = (i5 - i6) / 2.0f;
        this.d = f4;
        if (z || z2) {
            if ((z && circularProgressIndicatorSpec.e == 2) || (z2 && circularProgressIndicatorSpec.f == 1)) {
                this.d = (((1.0f - f) * i6) / 2.0f) + f4;
            } else if ((z && circularProgressIndicatorSpec.e == 1) || (z2 && circularProgressIndicatorSpec.f == 2)) {
                this.d = f4 - (((1.0f - f) * i6) / 2.0f);
            }
        }
        if (z2 && circularProgressIndicatorSpec.f == 3) {
            this.f = f;
        } else {
            this.f = 1.0f;
        }
    }

    @Override // defpackage.r13
    public final void c(Canvas canvas, Paint paint, q13 q13Var, int i2) {
        int iJ = lb0.j(q13Var.c, i2);
        float f = q13Var.a;
        float f2 = q13Var.b;
        int i3 = q13Var.d;
        g(canvas, paint, f, f2, iJ, i3, i3);
    }

    @Override // defpackage.r13
    public final void d(Canvas canvas, Paint paint, float f, float f2, int i2, int i3, int i4) {
        g(canvas, paint, f, f2, lb0.j(i2, i3), i4, i4);
    }

    @Override // defpackage.r13
    public final int e() {
        return i();
    }

    @Override // defpackage.r13
    public final int f() {
        return i();
    }

    public final void g(Canvas canvas, Paint paint, float f, float f2, int i2, int i3, int i4) {
        float f3 = f2 >= f ? f2 - f : (f2 + 1.0f) - f;
        float f4 = f % 1.0f;
        if (this.f < 1.0f) {
            float f5 = f4 + f3;
            if (f5 > 1.0f) {
                g(canvas, paint, f4, 1.0f, i2, i3, 0);
                g(canvas, paint, 1.0f, f5, i2, 0, i4);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.c / this.d);
        if (f4 == 0.0f && f3 >= 0.99f) {
            f3 += (((degrees * 2.0f) / 360.0f) * (f3 - 0.99f)) / 0.01f;
        }
        float fH = sa2.H(1.0f - this.f, 1.0f, f4);
        float fH2 = sa2.H(0.0f, this.f, f3);
        float degrees2 = (float) Math.toDegrees(i3 / this.d);
        float degrees3 = ((fH2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i4 / this.d));
        float f6 = (fH * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        paint.setAntiAlias(true);
        paint.setColor(i2);
        paint.setStrokeWidth(this.b);
        float f7 = degrees * 2.0f;
        if (degrees3 < f7) {
            float f8 = degrees3 / f7;
            paint.setStyle(Paint.Style.FILL);
            h(canvas, paint, (degrees * f8) + f6, this.c * 2.0f, this.b, f8);
            return;
        }
        float f9 = this.d;
        float f10 = -f9;
        RectF rectF = new RectF(f10, f10, f9, f9);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f11 = f6 + degrees;
        canvas.drawArc(rectF, f11, degrees3 - f7, false, paint);
        if (this.e || this.c <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        h(canvas, paint, f11, this.c * 2.0f, this.b, 1.0f);
        h(canvas, paint, (f6 + degrees3) - degrees, this.c * 2.0f, this.b, 1.0f);
    }

    public final void h(Canvas canvas, Paint paint, float f, float f2, float f3, float f4) {
        float fMin = (int) Math.min(f3, this.b);
        float f5 = f2 / 2.0f;
        float fMin2 = Math.min(f5, (this.c * fMin) / this.b);
        RectF rectF = new RectF((-fMin) / 2.0f, (-f2) / 2.0f, fMin / 2.0f, f5);
        canvas.save();
        double d = f;
        canvas.translate((float) (Math.cos(Math.toRadians(d)) * ((double) this.d)), (float) (Math.sin(Math.toRadians(d)) * ((double) this.d)));
        canvas.rotate(f);
        canvas.scale(f4, f4);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    public final int i() {
        sg0 sg0Var = this.a;
        return (((CircularProgressIndicatorSpec) sg0Var).f1051i * 2) + ((CircularProgressIndicatorSpec) sg0Var).f1050h;
    }

    @Override // defpackage.r13
    public final void b(Canvas canvas, Paint paint, int i2, int i3) {
    }
}
