package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ri6 implements x49 {
    public final x49 a;
    public final long b;

    public ri6(x49 x49Var, long j) {
        this.a = x49Var;
        this.b = j;
    }

    @Override // defpackage.x49
    public final int f(b72 b72Var, k42 k42Var, int i2) {
        int iF = this.a.f(b72Var, k42Var, i2);
        if (iF == -4) {
            k42Var.f = Math.max(0L, k42Var.f + this.b);
        }
        return iF;
    }

    @Override // defpackage.x49
    public final boolean isReady() {
        return this.a.isReady();
    }

    @Override // defpackage.x49
    public final void maybeThrowError() {
        this.a.maybeThrowError();
    }

    @Override // defpackage.x49
    public final int skipData(long j) {
        return this.a.skipData(j - this.b);
    }
}
