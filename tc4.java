package defpackage;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tc4 extends lo1 {
    public float u0 = -1.0f;
    public int v0 = -1;
    public int w0 = -1;
    public tn1 x0 = this.K;
    public int y0 = 0;
    public boolean z0;

    public tc4() {
        this.S.clear();
        this.S.add(this.x0);
        int length = this.R.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.R[i2] = this.x0;
        }
    }

    @Override // defpackage.lo1
    public final boolean E() {
        return this.z0;
    }

    @Override // defpackage.lo1
    public final boolean F() {
        return this.z0;
    }

    @Override // defpackage.lo1
    public final void b(et5 et5Var, boolean z) {
        mo1 mo1Var = (mo1) this.V;
        if (mo1Var == null) {
            return;
        }
        Object objK = mo1Var.k(ConstraintAnchor$Type.LEFT);
        Object objK2 = mo1Var.k(ConstraintAnchor$Type.RIGHT);
        lo1 lo1Var = this.V;
        boolean z2 = lo1Var != null && lo1Var.U[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (this.y0 == 0) {
            objK = mo1Var.k(ConstraintAnchor$Type.TOP);
            objK2 = mo1Var.k(ConstraintAnchor$Type.BOTTOM);
            lo1 lo1Var2 = this.V;
            z2 = lo1Var2 != null && lo1Var2.U[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.z0) {
            tn1 tn1Var = this.x0;
            if (tn1Var.c) {
                tp9 tp9VarK = et5Var.k(tn1Var);
                et5Var.d(tp9VarK, this.x0.d());
                if (this.v0 != -1) {
                    if (z2) {
                        et5Var.f(et5Var.k(objK2), tp9VarK, 0, 5);
                    }
                } else if (this.w0 != -1 && z2) {
                    tp9 tp9VarK2 = et5Var.k(objK2);
                    et5Var.f(tp9VarK, et5Var.k(objK), 0, 5);
                    et5Var.f(tp9VarK2, tp9VarK, 0, 5);
                }
                this.z0 = false;
                return;
            }
        }
        if (this.v0 != -1) {
            tp9 tp9VarK3 = et5Var.k(this.x0);
            et5Var.e(tp9VarK3, et5Var.k(objK), this.v0, 8);
            if (z2) {
                et5Var.f(et5Var.k(objK2), tp9VarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.w0 != -1) {
            tp9 tp9VarK4 = et5Var.k(this.x0);
            tp9 tp9VarK5 = et5Var.k(objK2);
            et5Var.e(tp9VarK4, tp9VarK5, -this.w0, 8);
            if (z2) {
                et5Var.f(tp9VarK4, et5Var.k(objK), 0, 5);
                et5Var.f(tp9VarK5, tp9VarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.u0 != -1.0f) {
            tp9 tp9VarK6 = et5Var.k(this.x0);
            tp9 tp9VarK7 = et5Var.k(objK2);
            float f = this.u0;
            wy wyVarL = et5Var.l();
            wyVarL.d.g(tp9VarK6, -1.0f);
            wyVarL.d.g(tp9VarK7, f);
            et5Var.c(wyVarL);
        }
    }

    @Override // defpackage.lo1
    public final boolean c() {
        return true;
    }

    @Override // defpackage.lo1
    public final void h(lo1 lo1Var, HashMap map) {
        super.h(lo1Var, map);
        tc4 tc4Var = (tc4) lo1Var;
        this.u0 = tc4Var.u0;
        this.v0 = tc4Var.v0;
        this.w0 = tc4Var.w0;
        v0(tc4Var.y0);
    }

    @Override // defpackage.lo1
    public final tn1 k(ConstraintAnchor$Type constraintAnchor$Type) {
        int i2 = sc4.a[constraintAnchor$Type.ordinal()];
        if (i2 == 1 || i2 == 2) {
            if (this.y0 == 1) {
                return this.x0;
            }
            return null;
        }
        if ((i2 == 3 || i2 == 4) && this.y0 == 0) {
            return this.x0;
        }
        return null;
    }

    @Override // defpackage.lo1
    public final void q0(et5 et5Var, boolean z) {
        if (this.V == null) {
            return;
        }
        tn1 tn1Var = this.x0;
        et5Var.getClass();
        int iN = et5.n(tn1Var);
        if (this.y0 == 1) {
            this.a0 = iN;
            this.b0 = 0;
            T(this.V.o());
            l0(0);
            return;
        }
        this.a0 = 0;
        this.b0 = iN;
        l0(this.V.u());
        T(0);
    }

    public final void r0(int i2) {
        this.x0.l(i2);
        this.z0 = true;
    }

    public final void s0(int i2) {
        if (i2 > -1) {
            this.u0 = -1.0f;
            this.v0 = i2;
            this.w0 = -1;
        }
    }

    public final void t0(int i2) {
        if (i2 > -1) {
            this.u0 = -1.0f;
            this.v0 = -1;
            this.w0 = i2;
        }
    }

    public final void u0(float f) {
        if (f > -1.0f) {
            this.u0 = f;
            this.v0 = -1;
            this.w0 = -1;
        }
    }

    public final void v0(int i2) {
        if (this.y0 == i2) {
            return;
        }
        this.y0 = i2;
        ArrayList arrayList = this.S;
        arrayList.clear();
        if (this.y0 == 1) {
            this.x0 = this.J;
        } else {
            this.x0 = this.K;
        }
        arrayList.add(this.x0);
        tn1[] tn1VarArr = this.R;
        int length = tn1VarArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            tn1VarArr[i3] = this.x0;
        }
    }
}
