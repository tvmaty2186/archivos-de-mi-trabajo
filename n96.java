package defpackage;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n96 {
    public static final Matrix a = new Matrix();
    public static final Matrix b = new Matrix();

    public static float a(float f, float f2, float f3) {
        return y02.a(f2, f, f3, f);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    public static void b(xu9 xu9Var, xu9 xu9Var2, float f, float f2, xu9 xu9Var3, float f3, float f4, float f5) {
        float fA;
        xu9Var.e(xu9Var2);
        Matrix matrix = xu9Var.a;
        if (!xu9.b(xu9Var2.e, xu9Var3.e)) {
            xu9Var.h(a(xu9Var2.e, xu9Var3.e, f5), f, f2);
        }
        float f6 = xu9Var2.f;
        float f7 = xu9Var3.f;
        if (Math.abs(f6 - f7) > 180.0f) {
            if (f6 < 0.0f) {
                f6 += 360.0f;
            }
            if (f7 < 0.0f) {
                f7 += 360.0f;
            }
            if (xu9.b(f6, f7)) {
                fA = Float.NaN;
            } else {
                fA = a(f6, f7, f5);
            }
        } else if (xu9.b(f6, f7)) {
            fA = Float.NaN;
        } else {
            fA = a(f6, f7, f5);
        }
        if (!Float.isNaN(fA)) {
            matrix.postRotate((-xu9Var.f) + fA, f, f2);
            xu9Var.g(false, true);
        }
        matrix.postTranslate(a(0.0f, f3 - f, f5), a(0.0f, f4 - f2, f5));
        xu9Var.g(false, false);
    }

    public static void c(RectF rectF, RectF rectF2, RectF rectF3, float f) {
        rectF.left = a(rectF2.left, rectF3.left, f);
        rectF.top = a(rectF2.top, rectF3.top, f);
        rectF.right = a(rectF2.right, rectF3.right, f);
        rectF.bottom = a(rectF2.bottom, rectF3.bottom, f);
    }

    public static float d(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }
}
