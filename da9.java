package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class da9 extends ia9 {
    public final long d;
    public final long e;
    public final List f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2607i;

    public da9(hg8 hg8Var, long j, long j2, long j3, long j4, List list, long j5, long j6, long j7) {
        super(hg8Var, j, j2);
        this.d = j3;
        this.e = j4;
        this.f = list;
        this.f2607i = j5;
        this.g = j6;
        this.f2606h = j7;
    }

    public final long b(long j, long j2) {
        long jD = d(j);
        return jD != -1 ? jD : (int) (f((j2 - this.f2606h) + this.f2607i, j) - c(j, j2));
    }

    public final long c(long j, long j2) {
        long jD = d(j);
        long j3 = this.d;
        if (jD == -1) {
            long j4 = this.g;
            if (j4 != C.TIME_UNSET) {
                return Math.max(j3, f((j2 - this.f2606h) - j4, j));
            }
        }
        return j3;
    }

    public abstract long d(long j);

    public final long e(long j, long j2) {
        long j3 = this.b;
        long j4 = this.d;
        List list = this.f;
        if (list != null) {
            return (((ga9) list.get((int) (j - j4))).b * 1000000) / j3;
        }
        long jD = d(j2);
        return (jD == -1 || j != (j4 + jD) - 1) ? (this.e * 1000000) / j3 : j2 - g(j);
    }

    public final long f(long j, long j2) {
        long jD = d(j2);
        long j3 = this.d;
        if (jD != 0) {
            if (this.f != null) {
                long j4 = (jD + j3) - 1;
                long j5 = j3;
                while (j5 <= j4) {
                    long j6 = ((j4 - j5) / 2) + j5;
                    long jG = g(j6);
                    if (jG < j) {
                        j5 = j6 + 1;
                    } else {
                        if (jG <= j) {
                            return j6;
                        }
                        j4 = j6 - 1;
                    }
                }
                return j5 == j3 ? j5 : j4;
            }
            long j7 = (j / ((this.e * 1000000) / this.b)) + j3;
            if (j7 >= j3) {
                return jD == -1 ? j7 : Math.min(j7, (j3 + jD) - 1);
            }
        }
        return j3;
    }

    public final long g(long j) {
        List list = this.f;
        long j2 = this.d;
        long j3 = list != null ? ((ga9) list.get((int) (j - j2))).a - this.c : (j - j2) * this.e;
        int i2 = jya.a;
        return jya.W(j3, 1000000L, this.b, RoundingMode.DOWN);
    }

    public abstract hg8 h(iu8 iu8Var, long j);

    public boolean i() {
        return this.f != null;
    }
}
