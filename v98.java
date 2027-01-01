package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class v98 implements w49 {
    public final int a;
    public final /* synthetic */ z98 b;

    public v98(z98 z98Var, int i2) {
        this.b = z98Var;
        this.a = i2;
    }

    @Override // defpackage.w49
    public final int a(j72 j72Var, j42 j42Var, int i2) {
        z98 z98Var = this.b;
        if (z98Var.v()) {
            return -3;
        }
        int i3 = this.a;
        z98Var.p(i3);
        int iY = z98Var.u[i3].y(j72Var, j42Var, i2, z98Var.O);
        if (iY == -3) {
            z98Var.q(i3);
        }
        return iY;
    }

    @Override // defpackage.w49
    public final boolean isReady() {
        z98 z98Var = this.b;
        return !z98Var.v() && z98Var.u[this.a].t(z98Var.O);
    }

    @Override // defpackage.w49
    public final void maybeThrowError() throws IOException {
        int i2 = this.a;
        z98 z98Var = this.b;
        z98Var.u[i2].v();
        mna mnaVar = z98Var.m;
        int iF = z98Var.d.f(z98Var.E);
        IOException iOException = (IOException) mnaVar.d;
        if (iOException != null) {
            throw iOException;
        }
        mw5 mw5Var = (mw5) mnaVar.b;
        if (mw5Var != null) {
            if (iF == Integer.MIN_VALUE) {
                iF = mw5Var.b;
            }
            IOException iOException2 = mw5Var.d;
            if (iOException2 != null && mw5Var.e > iF) {
                throw iOException2;
            }
        }
    }

    @Override // defpackage.w49
    public final int skipData(long j) {
        z98 z98Var = this.b;
        if (z98Var.v()) {
            return 0;
        }
        int i2 = this.a;
        z98Var.p(i2);
        u49 u49Var = z98Var.u[i2];
        int iR = u49Var.r(j, z98Var.O);
        u49Var.C(iR);
        if (iR == 0) {
            z98Var.q(i2);
        }
        return iR;
    }
}
