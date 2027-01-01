package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fa9 extends da9 {
    public final rl7 j;
    public final rl7 k;
    public final long l;

    public fa9(hg8 hg8Var, long j, long j2, long j3, long j4, long j5, List list, long j6, rl7 rl7Var, rl7 rl7Var2, long j7, long j8) {
        super(hg8Var, j, j2, j3, j5, list, j6, j7, j8);
        this.j = rl7Var;
        this.k = rl7Var2;
        this.l = j4;
    }

    @Override // defpackage.ia9
    public final hg8 a(ku8 ku8Var) {
        rl7 rl7Var = this.j;
        if (rl7Var == null) {
            return this.a;
        }
        b bVar = ku8Var.a;
        return new hg8(rl7Var.S(bVar.a, 0L, bVar.j, 0L), 0L, -1L);
    }

    @Override // defpackage.da9
    public final long d(long j) {
        List list = this.f;
        if (list != null) {
            return list.size();
        }
        long j2 = this.l;
        if (j2 != -1) {
            return (j2 - this.d) + 1;
        }
        if (j == C.TIME_UNSET) {
            return -1L;
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.b));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i2 = ok0.a;
        return new BigDecimal(bigIntegerMultiply).divide(new BigDecimal(bigIntegerMultiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // defpackage.da9
    public final hg8 h(iu8 iu8Var, long j) {
        List list = this.f;
        long j2 = this.d;
        long j3 = list != null ? ((ga9) list.get((int) (j - j2))).a : (j - j2) * this.e;
        b bVar = iu8Var.a;
        return new hg8(this.k.S(bVar.a, j, bVar.j, j3), 0L, -1L);
    }
}
