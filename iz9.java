package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class iz9 extends bh0 {
    public final ue0 q;
    public final String r;
    public final boolean s;
    public final rd1 t;
    public hza u;

    public iz9(b bVar, ue0 ue0Var, wh9 wh9Var) {
        super(bVar, ue0Var, wh9Var.g.toPaintCap(), wh9Var.f4498h.toPaintJoin(), wh9Var.f4499i, wh9Var.e, wh9Var.f, wh9Var.c, wh9Var.b);
        this.q = ue0Var;
        this.r = wh9Var.a;
        this.s = wh9Var.j;
        re0 re0VarC = wh9Var.d.c();
        this.t = (rd1) re0VarC;
        re0VarC.a(this);
        ue0Var.d(re0VarC);
    }

    @Override // defpackage.bh0, defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        super.c(j72Var, obj);
        PointF pointF = q26.a;
        rd1 rd1Var = this.t;
        if (obj == 2) {
            rd1Var.k(j72Var);
            return;
        }
        if (obj == q26.F) {
            hza hzaVar = this.u;
            ue0 ue0Var = this.q;
            if (hzaVar != null) {
                ue0Var.n(hzaVar);
            }
            hza hzaVar2 = new hza(j72Var, null);
            this.u = hzaVar2;
            hzaVar2.a(this);
            ue0Var.d(rd1Var);
        }
    }

    @Override // defpackage.bh0, defpackage.p13
    public final void e(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        if (this.s) {
            return;
        }
        rd1 rd1Var = this.t;
        int iM = rd1Var.m(rd1Var.b(), rd1Var.d());
        vm5 vm5Var = this.f348i;
        vm5Var.setColor(iM);
        hza hzaVar = this.u;
        if (hzaVar != null) {
            vm5Var.setColorFilter((ColorFilter) hzaVar.f());
        }
        super.e(canvas, matrix, i2, m23Var);
    }

    @Override // defpackage.fp1
    public final String getName() {
        return this.r;
    }
}
