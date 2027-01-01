package defpackage;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wq7 extends bib {
    @Override // defpackage.lo1
    public final void b(et5 et5Var, boolean z) {
        super.b(et5Var, z);
        if (this.v0 > 0) {
            lo1 lo1Var = this.u0[0];
            lo1Var.H();
            lo1Var.g0 = 0.5f;
            lo1Var.f0 = 0.5f;
            ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.LEFT;
            lo1Var.f(constraintAnchor$Type, this, constraintAnchor$Type, 0);
            ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.RIGHT;
            lo1Var.f(constraintAnchor$Type2, this, constraintAnchor$Type2, 0);
            ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.TOP;
            lo1Var.f(constraintAnchor$Type3, this, constraintAnchor$Type3, 0);
            ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.BOTTOM;
            lo1Var.f(constraintAnchor$Type4, this, constraintAnchor$Type4, 0);
        }
    }

    @Override // defpackage.bib
    public final void u0(int i2, int i3, int i4, int i5) {
        int iU = this.A0 + this.B0;
        int iO = this.w0 + this.x0;
        if (this.v0 > 0) {
            iU += this.u0[0].u();
            iO += this.u0[0].o();
        }
        int iMax = Math.max(this.d0, iU);
        int iMax2 = Math.max(this.e0, iO);
        if (i2 != 1073741824) {
            if (i2 == Integer.MIN_VALUE) {
                i3 = Math.min(iMax, i3);
            } else {
                i3 = i2 == 0 ? iMax : 0;
            }
        }
        if (i4 != 1073741824) {
            if (i4 == Integer.MIN_VALUE) {
                i5 = Math.min(iMax2, i5);
            } else {
                i5 = i4 == 0 ? iMax2 : 0;
            }
        }
        this.D0 = i3;
        this.E0 = i5;
        l0(i3);
        T(i5);
        this.C0 = this.v0 > 0;
    }
}
