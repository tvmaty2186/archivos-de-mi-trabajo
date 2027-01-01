package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y92 implements m99 {
    public final /* synthetic */ aa2 a;

    public y92(aa2 aa2Var) {
        this.a = aa2Var;
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        aa2 aa2Var = this.a;
        return (aa2Var.e * 1000000) / ((long) ((gy9) aa2Var.m).f);
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        aa2 aa2Var = this.a;
        long j2 = (((long) ((gy9) aa2Var.m).f) * j) / 1000000;
        long j3 = aa2Var.b;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
        long j4 = aa2Var.c;
        q99 q99Var = new q99(j, jya.i((bigIntegerValueOf.multiply(BigInteger.valueOf(j4 - j3)).divide(BigInteger.valueOf(aa2Var.e)).longValue() + j3) - 30000, aa2Var.b, j4 - 1));
        return new k99(q99Var, q99Var);
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return true;
    }
}
