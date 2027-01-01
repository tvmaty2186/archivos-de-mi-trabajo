package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cm implements vl7 {
    public final Path a;
    public final RectF b = new RectF();
    public final float[] c = new float[8];

    public cm(Path path) {
        this.a = path;
        new Matrix();
    }

    public final void a(o09 o09Var) {
        float f = o09Var.a;
        float f2 = o09Var.b;
        float f3 = o09Var.c;
        float f4 = o09Var.d;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        long j = o09Var.e;
        float fB = gs1.b(j);
        float[] fArr = this.c;
        fArr[0] = fB;
        fArr[1] = gs1.c(j);
        long j2 = o09Var.f;
        fArr[2] = gs1.b(j2);
        fArr[3] = gs1.c(j2);
        long j3 = o09Var.g;
        fArr[4] = gs1.b(j3);
        fArr[5] = gs1.c(j3);
        long j4 = o09Var.f3772h;
        fArr[6] = gs1.b(j4);
        fArr[7] = gs1.c(j4);
        this.a.addRoundRect(rectF, fArr, Path.Direction.CCW);
    }

    public final boolean b(vl7 vl7Var, vl7 vl7Var2, int i2) {
        Path.Op op;
        if (i2 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i2 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i2 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i2 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(vl7Var instanceof cm)) {
            zg0.v("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = ((cm) vl7Var).a;
        if (vl7Var2 instanceof cm) {
            return this.a.op(path, ((cm) vl7Var2).a, op);
        }
        zg0.v("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void c() {
        this.a.reset();
    }
}
