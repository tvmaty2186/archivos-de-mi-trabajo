package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sp9 extends ue0 {
    public final RectF D;
    public final vm5 E;
    public final float[] F;
    public final Path G;
    public final co5 H;
    public hza I;
    public hza J;

    public sp9(b bVar, co5 co5Var) {
        super(bVar, co5Var);
        this.D = new RectF();
        vm5 vm5Var = new vm5();
        this.E = vm5Var;
        this.F = new float[8];
        this.G = new Path();
        this.H = co5Var;
        vm5Var.setAlpha(0);
        vm5Var.setStyle(Paint.Style.FILL);
        vm5Var.setColor(co5Var.l);
    }

    @Override // defpackage.ue0, defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        super.b(rectF, matrix, z);
        co5 co5Var = this.H;
        float f = co5Var.j;
        float f2 = co5Var.k;
        RectF rectF2 = this.D;
        rectF2.set(0.0f, 0.0f, f, f2);
        this.n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // defpackage.ue0, defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        super.c(j72Var, obj);
        if (obj == q26.F) {
            this.I = new hza(j72Var, null);
        } else if (obj == 1) {
            this.J = new hza(j72Var, null);
        }
    }

    @Override // defpackage.ue0
    public final void j(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        co5 co5Var = this.H;
        int iAlpha = Color.alpha(co5Var.l);
        if (iAlpha == 0) {
            return;
        }
        hza hzaVar = this.J;
        Integer num = hzaVar == null ? null : (Integer) hzaVar.f();
        vm5 vm5Var = this.E;
        if (num != null) {
            vm5Var.setColor(num.intValue());
        } else {
            vm5Var.setColor(co5Var.l);
        }
        re0 re0Var = this.w.j;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (re0Var == null ? 100 : ((Integer) re0Var.f()).intValue())) / 100.0f) * (i2 / 255.0f) * 255.0f);
        vm5Var.setAlpha(iIntValue);
        if (m23Var == null || Color.alpha(m23Var.d) <= 0) {
            vm5Var.clearShadowLayer();
        } else {
            vm5Var.setShadowLayer(Math.max(m23Var.a, Float.MIN_VALUE), m23Var.b, m23Var.c, m23Var.d);
        }
        hza hzaVar2 = this.I;
        if (hzaVar2 != null) {
            vm5Var.setColorFilter((ColorFilter) hzaVar2.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = co5Var.j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = co5Var.k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            Path path = this.G;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, vm5Var);
        }
    }
}
