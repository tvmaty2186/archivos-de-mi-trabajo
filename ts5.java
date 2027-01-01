package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ts5 extends r13 {
    public float b;
    public float c;
    public float d;
    public boolean e;
    public float f;

    @Override // defpackage.r13
    public final void a(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        this.b = rect.width();
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.a;
        float f2 = linearProgressIndicatorSpec.a;
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - f2) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (linearProgressIndicatorSpec.j) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f3 = this.b / 2.0f;
        float f4 = f2 / 2.0f;
        canvas.clipRect(-f3, -f4, f3, f4);
        int i2 = linearProgressIndicatorSpec.a;
        int i3 = i2 / 2;
        int i4 = linearProgressIndicatorSpec.b;
        this.e = i3 == i4;
        this.c = i2 * f;
        this.d = Math.min(i2 / 2, i4) * f;
        if (z || z2) {
            if ((z && linearProgressIndicatorSpec.e == 2) || (z2 && linearProgressIndicatorSpec.f == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z || (z2 && linearProgressIndicatorSpec.f != 3)) {
                canvas.translate(0.0f, ((1.0f - f) * linearProgressIndicatorSpec.a) / 2.0f);
            }
        }
        if (z2 && linearProgressIndicatorSpec.f == 3) {
            this.f = f;
        } else {
            this.f = 1.0f;
        }
    }

    @Override // defpackage.r13
    public final void b(Canvas canvas, Paint paint, int i2, int i3) {
        int iJ = lb0.j(i2, i3);
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.a;
        if (linearProgressIndicatorSpec.k <= 0 || iJ == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iJ);
        PointF pointF = new PointF((this.b / 2.0f) - (this.c / 2.0f), 0.0f);
        int i4 = linearProgressIndicatorSpec.k;
        h(canvas, paint, pointF, null, i4, i4);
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
        return ((LinearProgressIndicatorSpec) this.a).a;
    }

    @Override // defpackage.r13
    public final int f() {
        return -1;
    }

    public final void g(Canvas canvas, Paint paint, float f, float f2, int i2, int i3, int i4) {
        float f3;
        float fN = w34.n(f, 0.0f, 1.0f);
        float fN2 = w34.n(f2, 0.0f, 1.0f);
        float fH = sa2.H(1.0f - this.f, 1.0f, fN);
        float fH2 = sa2.H(1.0f - this.f, 1.0f, fN2);
        int iN = (int) ((w34.n(fH, 0.0f, 0.01f) * i3) / 0.01f);
        float fN3 = 1.0f - w34.n(fH2, 0.99f, 1.0f);
        float f4 = this.b;
        int i5 = (int) ((fH * f4) + iN);
        int i6 = (int) ((fH2 * f4) - ((int) ((fN3 * i4) / 0.01f)));
        float f5 = (-f4) / 2.0f;
        if (i5 <= i6) {
            float f6 = this.d;
            float f7 = i5 + f6;
            float f8 = i6 - f6;
            float f9 = f6 * 2.0f;
            paint.setColor(i2);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.c);
            if (f7 >= f8) {
                h(canvas, paint, new PointF(f7 + f5, 0.0f), new PointF(f8 + f5, 0.0f), f9, this.c);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(this.e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f10 = f7 + f5;
            float f11 = f8 + f5;
            canvas.drawLine(f10, 0.0f, f11, 0.0f, paint);
            if (this.e || this.d <= 0.0f) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            if (f7 > 0.0f) {
                f3 = f9;
                h(canvas, paint, new PointF(f10, 0.0f), null, f3, this.c);
            } else {
                f3 = f9;
            }
            if (f8 < this.b) {
                h(canvas, paint, new PointF(f11, 0.0f), null, f3, this.c);
            }
        }
    }

    public final void h(Canvas canvas, Paint paint, PointF pointF, PointF pointF2, float f, float f2) {
        float fMin = Math.min(f2, this.c);
        float f3 = f / 2.0f;
        float fMin2 = Math.min(f3, (this.d * fMin) / this.c);
        RectF rectF = new RectF((-f) / 2.0f, (-fMin) / 2.0f, f3, fMin / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pointF2 != null) {
            canvas.translate(pointF2.x, pointF2.y);
            Path path = new Path();
            path.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.translate(-pointF2.x, -pointF2.y);
        }
        canvas.translate(pointF.x, pointF.y);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }
}
