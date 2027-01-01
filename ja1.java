package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ja1 implements x49 {
    public final x49 a;
    public boolean b;
    public final /* synthetic */ la1 c;

    public ja1(la1 la1Var, x49 x49Var) {
        this.c = la1Var;
        this.a = x49Var;
    }

    @Override // defpackage.x49
    public final int f(b72 b72Var, k42 k42Var, int i2) {
        la1 la1Var = this.c;
        if (la1Var.e()) {
            return -3;
        }
        if (this.b) {
            k42Var.b = 4;
            return -4;
        }
        int iF = this.a.f(b72Var, k42Var, i2);
        if (iF != -5) {
            long j = la1Var.f;
            if (j == Long.MIN_VALUE || ((iF != -4 || k42Var.f < j) && !(iF == -3 && la1Var.getBufferedPositionUs() == Long.MIN_VALUE && !k42Var.e))) {
                return iF;
            }
            k42Var.g();
            k42Var.b = 4;
            this.b = true;
            return -4;
        }
        ox3 ox3Var = (ox3) b72Var.c;
        ox3Var.getClass();
        int i3 = ox3Var.C;
        int i4 = ox3Var.B;
        if (i4 == 0 && i3 == 0) {
            return -5;
        }
        if (la1Var.e != 0) {
            i4 = 0;
        }
        if (la1Var.f != Long.MIN_VALUE) {
            i3 = 0;
        }
        nx3 nx3VarA = ox3Var.a();
        nx3VarA.A = i4;
        nx3VarA.B = i3;
        b72Var.c = new ox3(nx3VarA);
        return -5;
    }

    @Override // defpackage.x49
    public final boolean isReady() {
        return !this.c.e() && this.a.isReady();
    }

    @Override // defpackage.x49
    public final void maybeThrowError() {
        this.a.maybeThrowError();
    }

    @Override // defpackage.x49
    public final int skipData(long j) {
        if (this.c.e()) {
            return -3;
        }
        return this.a.skipData(j);
    }
}
