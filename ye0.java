package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ye0 extends kb6 {
    public final long k;
    public final long l;
    public pz m;
    public int[] n;

    public ye0(b22 b22Var, e22 e22Var, b bVar, int i2, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(b22Var, e22Var, bVar, i2, obj, j, j2, j5);
        this.k = j3;
        this.l = j4;
    }

    public final int c(int i2) {
        int[] iArr = this.n;
        bxb.n(iArr);
        return iArr[i2];
    }
}
