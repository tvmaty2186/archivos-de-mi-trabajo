package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ip3 extends my3 {
    public final long b;
    public final boolean c;
    public long d;

    public ip3(fq9 fq9Var, long j, boolean z) {
        super(fq9Var);
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.my3, defpackage.fq9
    public final long read(bt0 bt0Var, long j) throws IOException {
        bt0Var.getClass();
        long j2 = this.d;
        long j3 = this.b;
        if (j2 > j3) {
            j = 0;
        } else if (this.c) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1L;
            }
            j = Math.min(j, j4);
        }
        long j5 = super.read(bt0Var, j);
        if (j5 != -1) {
            this.d += j5;
        }
        long j6 = this.d;
        if ((j6 >= j3 || j5 != -1) && j6 <= j3) {
            return j5;
        }
        if (j5 > 0 && j6 > j3) {
            long j7 = bt0Var.b - (j6 - j3);
            bt0 bt0Var2 = new bt0();
            bt0Var2.j(bt0Var);
            bt0Var.write(bt0Var2, j7);
            bt0Var2.k();
        }
        StringBuilder sbR = ij6.r(j3, "expected ", " bytes but got ");
        sbR.append(this.d);
        throw new IOException(sbR.toString());
    }
}
