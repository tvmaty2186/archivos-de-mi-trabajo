package defpackage;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rc0 extends si4 {
    public int w0 = 0;
    public boolean x0 = true;
    public int y0 = 0;
    public boolean z0 = false;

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
        boolean z2;
        int i2;
        int i3;
        tn1[] tn1VarArr = this.R;
        tn1 tn1Var = this.J;
        tn1VarArr[0] = tn1Var;
        int i4 = 2;
        tn1 tn1Var2 = this.K;
        tn1VarArr[2] = tn1Var2;
        tn1 tn1Var3 = this.L;
        tn1VarArr[1] = tn1Var3;
        tn1 tn1Var4 = this.M;
        tn1VarArr[3] = tn1Var4;
        for (tn1 tn1Var5 : tn1VarArr) {
            tn1Var5.f4215i = et5Var.k(tn1Var5);
        }
        int i5 = this.w0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        tn1 tn1Var6 = tn1VarArr[i5];
        if (!this.z0) {
            u0();
        }
        if (this.z0) {
            this.z0 = false;
            int i6 = this.w0;
            if (i6 == 0 || i6 == 1) {
                et5Var.d(tn1Var.f4215i, this.a0);
                et5Var.d(tn1Var3.f4215i, this.a0);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    et5Var.d(tn1Var2.f4215i, this.b0);
                    et5Var.d(tn1Var4.f4215i, this.b0);
                    return;
                }
                return;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= this.v0) {
                z2 = false;
                break;
            }
            lo1 lo1Var = this.u0[i7];
            if ((this.x0 || lo1Var.c()) && ((((i3 = this.w0) == 0 || i3 == 1) && lo1Var.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && lo1Var.J.f != null && lo1Var.L.f != null) || ((i3 == 2 || i3 == 3) && lo1Var.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && lo1Var.K.f != null && lo1Var.M.f != null))) {
                z2 = true;
                break;
            }
            i7++;
        }
        boolean z3 = tn1Var.g() || tn1Var3.g();
        boolean z4 = tn1Var2.g() || tn1Var4.g();
        int i8 = !(!z2 && (((i2 = this.w0) == 0 && z3) || ((i2 == 2 && z4) || ((i2 == 1 && z3) || (i2 == 3 && z4))))) ? 4 : 5;
        int i9 = 0;
        while (i9 < this.v0) {
            lo1 lo1Var2 = this.u0[i9];
            if (this.x0 || lo1Var2.c()) {
                tp9 tp9VarK = et5Var.k(lo1Var2.R[this.w0]);
                tn1[] tn1VarArr2 = lo1Var2.R;
                int i10 = this.w0;
                tn1 tn1Var7 = tn1VarArr2[i10];
                tn1Var7.f4215i = tp9VarK;
                tn1 tn1Var8 = tn1Var7.f;
                int i11 = (tn1Var8 == null || tn1Var8.d != this) ? 0 : tn1Var7.g;
                if (i10 == 0 || i10 == i4) {
                    tp9 tp9Var = tn1Var6.f4215i;
                    int i12 = this.y0 - i11;
                    wy wyVarL = et5Var.l();
                    tp9 tp9VarM = et5Var.m();
                    tp9VarM.d = 0;
                    wyVarL.c(tp9Var, tp9VarK, tp9VarM, i12);
                    et5Var.c(wyVarL);
                } else {
                    tp9 tp9Var2 = tn1Var6.f4215i;
                    int i13 = this.y0 + i11;
                    wy wyVarL2 = et5Var.l();
                    tp9 tp9VarM2 = et5Var.m();
                    tp9VarM2.d = 0;
                    wyVarL2.b(tp9Var2, tp9VarK, tp9VarM2, i13);
                    et5Var.c(wyVarL2);
                }
                et5Var.e(tn1Var6.f4215i, tp9VarK, this.y0 + i11, i8);
            }
            i9++;
            i4 = 2;
        }
        int i14 = this.w0;
        if (i14 == 0) {
            et5Var.e(tn1Var3.f4215i, tn1Var.f4215i, 0, 8);
            et5Var.e(tn1Var.f4215i, this.V.L.f4215i, 0, 4);
            et5Var.e(tn1Var.f4215i, this.V.J.f4215i, 0, 0);
            return;
        }
        if (i14 == 1) {
            et5Var.e(tn1Var.f4215i, tn1Var3.f4215i, 0, 8);
            et5Var.e(tn1Var.f4215i, this.V.J.f4215i, 0, 4);
            et5Var.e(tn1Var.f4215i, this.V.L.f4215i, 0, 0);
        } else if (i14 == 2) {
            et5Var.e(tn1Var4.f4215i, tn1Var2.f4215i, 0, 8);
            et5Var.e(tn1Var2.f4215i, this.V.M.f4215i, 0, 4);
            et5Var.e(tn1Var2.f4215i, this.V.K.f4215i, 0, 0);
        } else if (i14 == 3) {
            et5Var.e(tn1Var2.f4215i, tn1Var4.f4215i, 0, 8);
            et5Var.e(tn1Var2.f4215i, this.V.K.f4215i, 0, 4);
            et5Var.e(tn1Var2.f4215i, this.V.M.f4215i, 0, 0);
        }
    }

    @Override // defpackage.lo1
    public final boolean c() {
        return true;
    }

    @Override // defpackage.si4, defpackage.lo1
    public final void h(lo1 lo1Var, HashMap map) {
        super.h(lo1Var, map);
        rc0 rc0Var = (rc0) lo1Var;
        this.w0 = rc0Var.w0;
        this.x0 = rc0Var.x0;
        this.y0 = rc0Var.y0;
    }

    @Override // defpackage.lo1
    public final String toString() {
        String strL = dv9.l(new StringBuilder("[Barrier] "), this.k0, " {");
        for (int i2 = 0; i2 < this.v0; i2++) {
            lo1 lo1Var = this.u0[i2];
            if (i2 > 0) {
                strL = strL.concat(", ");
            }
            StringBuilder sbN = js1.n(strL);
            sbN.append(lo1Var.k0);
            strL = sbN.toString();
        }
        return strL.concat("}");
    }

    public final boolean u0() {
        int i2;
        int i3;
        int i4;
        boolean z = true;
        int i5 = 0;
        while (true) {
            i2 = this.v0;
            if (i5 >= i2) {
                break;
            }
            lo1 lo1Var = this.u0[i5];
            if ((this.x0 || lo1Var.c()) && ((((i3 = this.w0) == 0 || i3 == 1) && !lo1Var.E()) || (((i4 = this.w0) == 2 || i4 == 3) && !lo1Var.F()))) {
                z = false;
            }
            i5++;
        }
        if (!z || i2 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.v0; i6++) {
            lo1 lo1Var2 = this.u0[i6];
            if (this.x0 || lo1Var2.c()) {
                if (!z2) {
                    int i7 = this.w0;
                    if (i7 == 0) {
                        iMax = lo1Var2.k(ConstraintAnchor$Type.LEFT).d();
                    } else if (i7 == 1) {
                        iMax = lo1Var2.k(ConstraintAnchor$Type.RIGHT).d();
                    } else if (i7 == 2) {
                        iMax = lo1Var2.k(ConstraintAnchor$Type.TOP).d();
                    } else if (i7 == 3) {
                        iMax = lo1Var2.k(ConstraintAnchor$Type.BOTTOM).d();
                    }
                    z2 = true;
                }
                int i8 = this.w0;
                if (i8 == 0) {
                    iMax = Math.min(iMax, lo1Var2.k(ConstraintAnchor$Type.LEFT).d());
                } else if (i8 == 1) {
                    iMax = Math.max(iMax, lo1Var2.k(ConstraintAnchor$Type.RIGHT).d());
                } else if (i8 == 2) {
                    iMax = Math.min(iMax, lo1Var2.k(ConstraintAnchor$Type.TOP).d());
                } else if (i8 == 3) {
                    iMax = Math.max(iMax, lo1Var2.k(ConstraintAnchor$Type.BOTTOM).d());
                }
            }
        }
        int i9 = iMax + this.y0;
        int i10 = this.w0;
        if (i10 == 0 || i10 == 1) {
            Q(i9, i9);
        } else {
            R(i9, i9);
        }
        this.z0 = true;
        return true;
    }

    public final int v0() {
        int i2 = this.w0;
        if (i2 == 0 || i2 == 1) {
            return 0;
        }
        return (i2 == 2 || i2 == 3) ? 1 : -1;
    }
}
