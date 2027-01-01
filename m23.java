package defpackage;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m23 {
    public float a;
    public float b;
    public float c;
    public int d;
    public float[] e = null;

    public m23(m23 m23Var) {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0;
        this.a = m23Var.a;
        this.b = m23Var.b;
        this.c = m23Var.c;
        this.d = m23Var.d;
    }

    public final void a(int i2, vm5 vm5Var) {
        int iAlpha = Color.alpha(this.d);
        int iC = fl6.c(i2);
        Matrix matrix = tya.a;
        int i3 = (int) ((((iAlpha / 255.0f) * iC) / 255.0f) * 255.0f);
        if (i3 <= 0) {
            vm5Var.clearShadowLayer();
        } else {
            vm5Var.setShadowLayer(Math.max(this.a, Float.MIN_VALUE), this.b, this.c, Color.argb(i3, Color.red(this.d), Color.green(this.d), Color.blue(this.d)));
        }
    }

    public final void b(int i2) {
        this.d = Color.argb(Math.round((fl6.c(i2) * Color.alpha(this.d)) / 255.0f), Color.red(this.d), Color.green(this.d), Color.blue(this.d));
    }

    public final void c(Matrix matrix) {
        if (this.e == null) {
            this.e = new float[2];
        }
        float[] fArr = this.e;
        fArr[0] = this.b;
        fArr[1] = this.c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.e;
        this.b = fArr2[0];
        this.c = fArr2[1];
        this.a = matrix.mapRadius(this.a);
    }
}
