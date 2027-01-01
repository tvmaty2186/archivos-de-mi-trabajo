package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ea9 extends da9 {
    public final List j;

    public ea9(hg8 hg8Var, long j, long j2, long j3, long j4, List list, long j5, List list2, long j6, long j7) {
        super(hg8Var, j, j2, j3, j4, list, j5, j6, j7);
        this.j = list2;
    }

    @Override // defpackage.da9
    public final long d(long j) {
        return this.j.size();
    }

    @Override // defpackage.da9
    public final hg8 h(iu8 iu8Var, long j) {
        return (hg8) this.j.get((int) (j - this.d));
    }

    @Override // defpackage.da9
    public final boolean i() {
        return true;
    }
}
