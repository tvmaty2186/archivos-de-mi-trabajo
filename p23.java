package defpackage;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p23 implements ne0 {
    public final ue0 a;
    public final ue0 b;
    public final rd1 c;
    public final pq3 d;
    public final pq3 e;
    public final pq3 f;
    public final pq3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Matrix f3851h;

    public p23(ue0 ue0Var, ue0 ue0Var2, x72 x72Var) {
        this.b = ue0Var;
        this.a = ue0Var2;
        re0 re0VarC = ((wm) x72Var.b).c();
        this.c = (rd1) re0VarC;
        re0VarC.a(this);
        ue0Var2.d(re0VarC);
        pq3 pq3VarC = ((xm) x72Var.c).c();
        this.d = pq3VarC;
        pq3VarC.a(this);
        ue0Var2.d(pq3VarC);
        pq3 pq3VarC2 = ((xm) x72Var.d).c();
        this.e = pq3VarC2;
        pq3VarC2.a(this);
        ue0Var2.d(pq3VarC2);
        pq3 pq3VarC3 = ((xm) x72Var.e).c();
        this.f = pq3VarC3;
        pq3VarC3.a(this);
        ue0Var2.d(pq3VarC3);
        pq3 pq3VarC4 = ((xm) x72Var.f).c();
        this.g = pq3VarC4;
        pq3VarC4.a(this);
        ue0Var2.d(pq3VarC4);
    }

    public final m23 a(Matrix matrix, int i2) {
        float fM = this.e.m() * 0.017453292f;
        float fFloatValue = ((Float) this.f.f()).floatValue();
        double d = fM;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.g.f()).floatValue();
        int iIntValue = ((Integer) this.c.f()).intValue();
        int iArgb = Color.argb(Math.round((((Float) this.d.f()).floatValue() * i2) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        m23 m23Var = new m23();
        m23Var.a = fFloatValue2 * 0.33f;
        m23Var.b = fSin;
        m23Var.c = fCos;
        m23Var.d = iArgb;
        m23Var.e = null;
        m23Var.c(matrix);
        if (this.f3851h == null) {
            this.f3851h = new Matrix();
        }
        this.a.w.e().invert(this.f3851h);
        m23Var.c(this.f3851h);
        return m23Var;
    }

    public final void b(j72 j72Var) {
        this.d.k(new o23(j72Var));
    }

    @Override // defpackage.ne0
    public final void f() {
        this.b.f();
    }
}
