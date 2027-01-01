package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class x61 implements w49 {
    public final y61 a;
    public final u49 b;
    public final int c;
    public boolean d;
    public final /* synthetic */ y61 e;

    public x61(y61 y61Var, y61 y61Var2, u49 u49Var, int i2) {
        this.e = y61Var;
        this.a = y61Var2;
        this.b = u49Var;
        this.c = i2;
    }

    @Override // defpackage.w49
    public final int a(j72 j72Var, j42 j42Var, int i2) {
        y61 y61Var = this.e;
        if (y61Var.k()) {
            return -3;
        }
        ye0 ye0Var = y61Var.v;
        u49 u49Var = this.b;
        if (ye0Var != null && ye0Var.c(this.c + 1) <= u49Var.p()) {
            return -3;
        }
        b();
        return u49Var.y(j72Var, j42Var, i2, y61Var.y);
    }

    public final void b() {
        if (this.d) {
            return;
        }
        y61 y61Var = this.e;
        u13 u13Var = y61Var.g;
        int[] iArr = y61Var.b;
        int i2 = this.c;
        u13Var.b(iArr[i2], y61Var.c[i2], 0, null, y61Var.t);
        this.d = true;
    }

    @Override // defpackage.w49
    public final boolean isReady() {
        y61 y61Var = this.e;
        return !y61Var.k() && this.b.t(y61Var.y);
    }

    @Override // defpackage.w49
    public final int skipData(long j) {
        y61 y61Var = this.e;
        if (y61Var.k()) {
            return 0;
        }
        boolean z = y61Var.y;
        u49 u49Var = this.b;
        int iR = u49Var.r(j, z);
        ye0 ye0Var = y61Var.v;
        if (ye0Var != null) {
            iR = Math.min(iR, ye0Var.c(this.c + 1) - u49Var.p());
        }
        u49Var.C(iR);
        if (iR > 0) {
            b();
        }
        return iR;
    }

    @Override // defpackage.w49
    public final void maybeThrowError() {
    }
}
