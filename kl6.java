package defpackage;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kl6 implements v99 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public kl6(long[] jArr, long[] jArr2, long j) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == C.TIME_UNSET ? iya.y(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair b(long j, long[] jArr, long[] jArr2) {
        int iE = iya.e(jArr, j, true);
        long j2 = jArr[iE];
        long j3 = jArr2[iE];
        int i2 = iE + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i2];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i2] - j3))) + j3));
    }

    @Override // defpackage.v99
    public final long a() {
        return -1L;
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        return this.c;
    }

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        Pair pairB = b(iya.G(iya.i(j, 0L, this.c)), this.b, this.a);
        r99 r99Var = new r99(iya.y(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue());
        return new l99(r99Var, r99Var);
    }

    @Override // defpackage.v99
    public final long getTimeUs(long j) {
        return iya.y(((Long) b(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return true;
    }
}
