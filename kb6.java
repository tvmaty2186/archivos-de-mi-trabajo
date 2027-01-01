package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class kb6 extends s61 {
    public final long j;

    public kb6(b22 b22Var, e22 e22Var, b bVar, int i2, Object obj, long j, long j2, long j3) {
        super(b22Var, e22Var, 1, bVar, i2, obj, j, j2);
        bVar.getClass();
        this.j = j3;
    }

    public long a() {
        long j = this.j;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public abstract boolean b();
}
