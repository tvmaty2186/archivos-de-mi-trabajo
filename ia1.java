package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ia1 implements w49 {
    public final w49 a;
    public boolean b;
    public final /* synthetic */ ka1 c;

    public ia1(ka1 ka1Var, w49 w49Var) {
        this.c = ka1Var;
        this.a = w49Var;
    }

    @Override // defpackage.w49
    public final int a(j72 j72Var, j42 j42Var, int i2) {
        ka1 ka1Var = this.c;
        if (ka1Var.a()) {
            return -3;
        }
        if (this.b) {
            j42Var.b = 4;
            return -4;
        }
        long bufferedPositionUs = ka1Var.getBufferedPositionUs();
        int iA = this.a.a(j72Var, j42Var, i2);
        if (iA != -5) {
            long j = ka1Var.f;
            if (j == Long.MIN_VALUE || ((iA != -4 || j42Var.g < j) && !(iA == -3 && bufferedPositionUs == Long.MIN_VALUE && !j42Var.f))) {
                return iA;
            }
            j42Var.g();
            j42Var.b = 4;
            this.b = true;
            return -4;
        }
        b bVar = (b) j72Var.c;
        bVar.getClass();
        int i3 = bVar.H;
        int i4 = bVar.G;
        if (i4 == 0 && i3 == 0) {
            return -5;
        }
        if (ka1Var.e != 0) {
            i4 = 0;
        }
        if (ka1Var.f != Long.MIN_VALUE) {
            i3 = 0;
        }
        mx3 mx3VarA = bVar.a();
        mx3VarA.F = i4;
        mx3VarA.G = i3;
        j72Var.c = new b(mx3VarA);
        return -5;
    }

    @Override // defpackage.w49
    public final boolean isReady() {
        return !this.c.a() && this.a.isReady();
    }

    @Override // defpackage.w49
    public final void maybeThrowError() {
        this.a.maybeThrowError();
    }

    @Override // defpackage.w49
    public final int skipData(long j) {
        if (this.c.a()) {
            return -3;
        }
        return this.a.skipData(j);
    }
}
