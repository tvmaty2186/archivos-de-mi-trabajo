package defpackage;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bib extends si4 {
    public int w0 = 0;
    public int x0 = 0;
    public int y0 = 0;
    public int z0 = 0;
    public int A0 = 0;
    public int B0 = 0;
    public boolean C0 = false;
    public int D0 = 0;
    public int E0 = 0;
    public final ci0 F0 = new ci0();
    public di0 G0 = null;

    @Override // defpackage.si4
    public final void t0() {
        for (int i2 = 0; i2 < this.v0; i2++) {
            lo1 lo1Var = this.u0[i2];
            if (lo1Var != null) {
                lo1Var.G = true;
            }
        }
    }

    public abstract void u0(int i2, int i3, int i4, int i5);

    public final void v0(lo1 lo1Var, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i3) {
        di0 di0Var;
        lo1 lo1Var2;
        while (true) {
            di0Var = this.G0;
            if (di0Var != null || (lo1Var2 = this.V) == null) {
                break;
            } else {
                this.G0 = ((mo1) lo1Var2).y0;
            }
        }
        ci0 ci0Var = this.F0;
        ci0Var.a = constraintWidget$DimensionBehaviour;
        ci0Var.b = constraintWidget$DimensionBehaviour2;
        ci0Var.c = i2;
        ci0Var.d = i3;
        ((b) di0Var).c(lo1Var, ci0Var);
        lo1Var.l0(ci0Var.e);
        lo1Var.T(ci0Var.f);
        lo1Var.E = ci0Var.f447h;
        lo1Var.M(ci0Var.g);
    }
}
