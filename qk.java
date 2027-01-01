package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qk implements d01 {
    public Canvas a = rk.a;
    public final Rect b = new Rect();
    public final Rect c = new Rect();

    @Override // defpackage.d01
    public final void a(wl wlVar, long j, b17 b17Var) {
        this.a.drawBitmap(x20.c(wlVar), vc7.b(j), vc7.c(j), (Paint) b17Var.c);
    }

    @Override // defpackage.d01
    public final void b(float f, float f2, float f3, float f4, int i2) {
        this.a.clipRect(f, f2, f3, f4, i2 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.d01
    public final void c(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.d01
    public final void d(bp8 bp8Var, b17 b17Var) {
        this.a.saveLayer(bp8Var.a, bp8Var.b, bp8Var.c, bp8Var.d, (Paint) b17Var.c, 31);
    }

    @Override // defpackage.d01
    public final void e(float f, float f2, float f3, float f4, float f5, float f6, b17 b17Var) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) b17Var.c);
    }

    @Override // defpackage.d01
    public final void f(float f, long j, b17 b17Var) {
        this.a.drawCircle(vc7.b(j), vc7.c(j), f, (Paint) b17Var.c);
    }

    @Override // defpackage.d01
    public final void g() {
        sa2.r(this.a, false);
    }

    @Override // defpackage.d01
    public final void h(vl7 vl7Var, b17 b17Var) {
        vl7Var.getClass();
        Canvas canvas = this.a;
        if (vl7Var instanceof cm) {
            canvas.drawPath(((cm) vl7Var).a, (Paint) b17Var.c);
        } else {
            zg0.v("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.d01
    public final void i(vl7 vl7Var) {
        vl7Var.getClass();
        Canvas canvas = this.a;
        if (vl7Var instanceof cm) {
            canvas.clipPath(((cm) vl7Var).a, Region.Op.INTERSECT);
        } else {
            zg0.v("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.d01
    public final void j(float f, float f2, float f3, float f4, float f5, float f6, b17 b17Var) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) b17Var.c);
    }

    @Override // defpackage.d01
    public final void k(wl wlVar, long j, long j2, long j3, long j4, b17 b17Var) {
        wlVar.getClass();
        Canvas canvas = this.a;
        Bitmap bitmapC = x20.c(wlVar);
        int i2 = c05.c;
        int i3 = (int) (j >> 32);
        Rect rect = this.b;
        rect.left = i3;
        int i4 = (int) (j & 4294967295L);
        rect.top = i4;
        rect.right = i3 + ((int) (j2 >> 32));
        rect.bottom = i4 + ((int) (j2 & 4294967295L));
        Unit unit = Unit.a;
        int i5 = (int) (j3 >> 32);
        Rect rect2 = this.c;
        rect2.left = i5;
        int i6 = (int) (j3 & 4294967295L);
        rect2.top = i6;
        rect2.right = i5 + ((int) (j4 >> 32));
        rect2.bottom = i6 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(bitmapC, rect, rect2, (Paint) b17Var.c);
    }

    @Override // defpackage.d01
    public final void l() {
        this.a.scale(-1.0f, 1.0f);
    }

    @Override // defpackage.d01
    public final void m() {
        this.a.restore();
    }

    @Override // defpackage.d01
    public final void n() {
        sa2.r(this.a, true);
    }

    @Override // defpackage.d01
    public final void o() {
        this.a.save();
    }

    @Override // defpackage.d01
    public final void p(float[] fArr) {
        fArr.getClass();
        fArr.getClass();
        int i2 = 0;
        while (i2 < 4) {
            int i3 = 0;
            while (i3 < 4) {
                if (fArr[(i2 * 4) + i3] != (i2 == i3 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    float f = fArr[2];
                    if (f == 0.0f) {
                        float f2 = fArr[6];
                        if (f2 == 0.0f && fArr[10] == 1.0f && fArr[14] == 0.0f) {
                            float f3 = fArr[8];
                            if (f3 == 0.0f && fArr[9] == 0.0f && fArr[11] == 0.0f) {
                                float f4 = fArr[0];
                                float f5 = fArr[1];
                                float f6 = fArr[3];
                                float f7 = fArr[4];
                                float f8 = fArr[5];
                                float f9 = fArr[7];
                                float f10 = fArr[12];
                                float f11 = fArr[13];
                                float f12 = fArr[15];
                                fArr[0] = f4;
                                fArr[1] = f7;
                                fArr[2] = f10;
                                fArr[3] = f5;
                                fArr[4] = f8;
                                fArr[5] = f11;
                                fArr[6] = f6;
                                fArr[7] = f9;
                                fArr[8] = f12;
                                matrix.setValues(fArr);
                                fArr[0] = f4;
                                fArr[1] = f5;
                                fArr[2] = f;
                                fArr[3] = f6;
                                fArr[4] = f7;
                                fArr[5] = f8;
                                fArr[6] = f2;
                                fArr[7] = f9;
                                fArr[8] = f3;
                                this.a.concat(matrix);
                                return;
                            }
                        }
                    }
                    zg0.p("Android does not support arbitrary transforms");
                    return;
                }
                i3++;
            }
            i2++;
        }
    }

    @Override // defpackage.d01
    public final void q(float f, float f2, float f3, float f4, b17 b17Var) {
        b17Var.getClass();
        this.a.drawRect(f, f2, f3, f4, (Paint) b17Var.c);
    }

    public final void r(Canvas canvas) {
        canvas.getClass();
        this.a = canvas;
    }
}
