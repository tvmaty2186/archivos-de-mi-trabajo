package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bv9 {
    public static final xu9 f = new xu9();
    public static final Rect g = new Rect();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f381h = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Point f382i = new Point();
    public static final PointF j = new PointF();
    public final og9 a;
    public final axb b;
    public final eo6 c;
    public boolean d = true;
    public float e;

    public bv9(og9 og9Var) {
        this.a = og9Var;
        this.b = new axb(og9Var);
        this.c = new eo6(og9Var);
    }

    public static float a(float f2, float f3, float f4, float f5, float f6) {
        float f7;
        if (f6 != 0.0f) {
            float f8 = (f2 + f3) * 0.5f;
            if (f8 >= f4 || f2 >= f3) {
                f7 = (f8 <= f5 || f2 <= f3) ? 0.0f : (f8 - f5) / f6;
            } else {
                f7 = (f4 - f8) / f6;
            }
            if (f7 != 0.0f) {
                if (f7 > 1.0f) {
                    f7 = 1.0f;
                }
                return f2 - ((f2 - f3) * ((float) Math.sqrt(f7)));
            }
        }
        return f2;
    }

    public final void b(xu9 xu9Var) {
        float f2 = this.e;
        if (f2 > 0.0f) {
            xu9Var.d(xu9Var.c, xu9Var.d, xu9Var.e * f2, xu9Var.f);
        }
    }

    public final boolean c(xu9 xu9Var, xu9 xu9Var2, float f2, float f3, boolean z, boolean z2, boolean z3) {
        float f4;
        float f5;
        float f6;
        og9 og9Var = this.a;
        boolean z4 = false;
        if (og9Var.z > 0) {
            return false;
        }
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            Point point = f382i;
            tb4.a(og9Var, point);
            f4 = point.x;
            f5 = point.y;
        } else {
            f4 = f2;
            f5 = f3;
        }
        if (z3 && og9Var.v) {
            float fRound = Math.round(xu9Var.f / 90.0f) * 90.0f;
            if (!xu9.b(fRound, xu9Var.f)) {
                xu9Var.a.postRotate((-xu9Var.f) + fRound, f4, f5);
                xu9Var.g(false, true);
                z4 = true;
            }
        }
        axb axbVar = this.b;
        axbVar.a(xu9Var);
        float f7 = axbVar.b;
        float f8 = axbVar.c;
        float f9 = z2 ? og9Var.k : 1.0f;
        float f10 = f7 / f9;
        float f11 = f8 * f9;
        float fD = n96.d(xu9Var.e, f10, f11);
        if (xu9Var2 != null) {
            float f12 = xu9Var2.e;
            if (f9 != 1.0f) {
                if (fD >= f7 || fD >= f12) {
                    f6 = (fD <= f8 || fD <= f12) ? 0.0f : (fD - f8) / (f11 - f8);
                } else {
                    f6 = (f7 - fD) / (f7 - f10);
                }
                if (f6 != 0.0f) {
                    fD = y02.a(f12, fD, (float) Math.sqrt(f6), fD);
                }
            }
        }
        if (!xu9.b(fD, xu9Var.e)) {
            xu9Var.h(fD, f4, f5);
            z4 = true;
        }
        float f13 = z ? og9Var.l : 0.0f;
        float f14 = z ? og9Var.m : 0.0f;
        eo6 eo6Var = this.c;
        eo6Var.b(xu9Var);
        float f15 = xu9Var.c;
        float f16 = xu9Var.d;
        eo6 eo6Var2 = this.c;
        PointF pointF = j;
        eo6Var2.a(f15, f16, f13, f14, pointF);
        float f17 = f13;
        float f18 = f14;
        float fA = pointF.x;
        float fA2 = pointF.y;
        if (fD < f7) {
            float fSqrt = (float) Math.sqrt((((fD * f9) / f7) - 1.0f) / (f9 - 1.0f));
            eo6Var.a(fA, fA2, 0.0f, 0.0f, pointF);
            float f19 = pointF.x;
            float f20 = pointF.y;
            fA = y02.a(fA, f19, fSqrt, f19);
            fA2 = y02.a(fA2, f20, fSqrt, f20);
        }
        if (xu9Var2 != null) {
            RectF rectF = eo6Var.b;
            float f21 = eo6Var.c;
            RectF rectF2 = f381h;
            if (f21 == 0.0f) {
                rectF2.set(rectF);
            } else {
                Matrix matrix = eo6.f;
                matrix.setRotate(f21, eo6Var.d, eo6Var.e);
                matrix.mapRect(rectF2, rectF);
            }
            fA = a(fA, xu9Var2.c, rectF2.left, rectF2.right, f17);
            fA2 = a(fA2, xu9Var2.d, rectF2.top, rectF2.bottom, f18);
        }
        if (xu9.b(fA, xu9Var.c) && xu9.b(fA2, xu9Var.d)) {
            return z4;
        }
        xu9Var.f(fA, fA2);
        return true;
    }

    public final boolean d(xu9 xu9Var) {
        if (!this.d) {
            c(xu9Var, xu9Var, Float.NaN, Float.NaN, false, false, true);
            return false;
        }
        axb axbVar = this.b;
        axbVar.a(xu9Var);
        xu9Var.d(0.0f, 0.0f, axbVar.d, 0.0f);
        Matrix matrix = tb4.a;
        xu9Var.c(matrix);
        og9 og9Var = this.a;
        Rect rect = g;
        tb4.b(matrix, og9Var, rect);
        xu9Var.f(rect.left, rect.top);
        boolean z = og9Var.f == 0 || og9Var.g == 0 || og9Var.a == 0 || og9Var.b == 0;
        this.d = z;
        return !z;
    }
}
