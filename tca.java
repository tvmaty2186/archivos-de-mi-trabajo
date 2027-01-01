package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tca implements w49 {
    public final w49 a;
    public final long b;

    public tca(w49 w49Var, long j) {
        this.a = w49Var;
        this.b = j;
    }

    @Override // defpackage.w49
    public final int a(j72 j72Var, j42 j42Var, int i2) {
        int iA = this.a.a(j72Var, j42Var, i2);
        if (iA == -4) {
            j42Var.g += this.b;
        }
        return iA;
    }

    @Override // defpackage.w49
    public final boolean isReady() {
        return this.a.isReady();
    }

    @Override // defpackage.w49
    public final void maybeThrowError() {
        this.a.maybeThrowError();
    }

    @Override // defpackage.w49
    public final int skipData(long j) {
        return this.a.skipData(j - this.b);
    }
}
