package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xu9 {
    public float c;
    public float d;
    public float f;
    public final Matrix a = new Matrix();
    public final float[] b = new float[9];
    public float e = 1.0f;

    public static int a(float f, float f2) {
        if (f > f2 + 0.001f) {
            return 1;
        }
        return f < f2 - 0.001f ? -1 : 0;
    }

    public static boolean b(float f, float f2) {
        return f >= f2 - 0.001f && f <= f2 + 0.001f;
    }

    public final void c(Matrix matrix) {
        matrix.set(this.a);
    }

    public final void d(float f, float f2, float f3, float f4) {
        while (f4 < -180.0f) {
            f4 += 360.0f;
        }
        while (f4 > 180.0f) {
            f4 -= 360.0f;
        }
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        Matrix matrix = this.a;
        matrix.reset();
        if (f3 != 1.0f) {
            matrix.postScale(f3, f3);
        }
        if (f4 != 0.0f) {
            matrix.postRotate(f4);
        }
        matrix.postTranslate(f, f2);
    }

    public final void e(xu9 xu9Var) {
        this.c = xu9Var.c;
        this.d = xu9Var.d;
        this.e = xu9Var.e;
        this.f = xu9Var.f;
        this.a.set(xu9Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xu9.class == obj.getClass()) {
            xu9 xu9Var = (xu9) obj;
            if (b(xu9Var.c, this.c) && b(xu9Var.d, this.d) && b(xu9Var.e, this.e) && b(xu9Var.f, this.f)) {
                return true;
            }
        }
        return false;
    }

    public final void f(float f, float f2) {
        this.a.postTranslate((-this.c) + f, (-this.d) + f2);
        g(false, false);
    }

    public final void g(boolean z, boolean z2) {
        Matrix matrix = this.a;
        float[] fArr = this.b;
        matrix.getValues(fArr);
        this.c = fArr[2];
        this.d = fArr[5];
        if (z) {
            this.e = (float) Math.hypot(fArr[1], fArr[4]);
        }
        if (z2) {
            this.f = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[4]));
        }
    }

    public final void h(float f, float f2, float f3) {
        float f4 = this.e;
        this.a.postScale(f / f4, f / f4, f2, f3);
        g(true, false);
    }

    public final int hashCode() {
        float f = this.c;
        int iFloatToIntBits = (f != 0.0f ? Float.floatToIntBits(f) : 0) * 31;
        float f2 = this.d;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.e;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
        float f4 = this.f;
        return iFloatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0);
    }

    public final String toString() {
        return "{x=" + this.c + ",y=" + this.d + ",zoom=" + this.e + ",rotation=" + this.f + "}";
    }
}
