package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lh9 extends ue0 {
    public final lp1 D;
    public final cm1 E;
    public final p23 F;

    public lh9(b bVar, co5 co5Var, cm1 cm1Var, v16 v16Var) {
        super(bVar, co5Var);
        this.E = cm1Var;
        lp1 lp1Var = new lp1(bVar, this, new ih9("__container", co5Var.a, false), v16Var);
        this.D = lp1Var;
        List list = Collections.EMPTY_LIST;
        lp1Var.g(list, list);
        x72 x72Var = this.p.x;
        if (x72Var != null) {
            this.F = new p23(this, this, x72Var);
        }
    }

    @Override // defpackage.ue0, defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        super.b(rectF, matrix, z);
        this.D.b(rectF, this.n, z);
    }

    @Override // defpackage.ue0, defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        super.c(j72Var, obj);
        PointF pointF = q26.a;
        p23 p23Var = this.F;
        if (obj == 5 && p23Var != null) {
            p23Var.c.k(j72Var);
            return;
        }
        if (obj == q26.B && p23Var != null) {
            p23Var.b(j72Var);
            return;
        }
        if (obj == q26.C && p23Var != null) {
            p23Var.e.k(j72Var);
            return;
        }
        if (obj == q26.D && p23Var != null) {
            p23Var.f.k(j72Var);
        } else {
            if (obj != q26.E || p23Var == null) {
                return;
            }
            p23Var.g.k(j72Var);
        }
    }

    @Override // defpackage.ue0
    public final void j(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        p23 p23Var = this.F;
        if (p23Var != null) {
            m23Var = p23Var.a(matrix, i2);
        }
        this.D.e(canvas, matrix, i2, m23Var);
    }

    @Override // defpackage.ue0
    public final ab6 k() {
        ab6 ab6Var = this.p.w;
        return ab6Var != null ? ab6Var : this.E.p.w;
    }

    @Override // defpackage.ue0
    public final void o(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        this.D.a(xl5Var, i2, arrayList, xl5Var2);
    }
}
