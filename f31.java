package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f31 extends t1a implements Comparable {
    public long j;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        f31 f31Var = (f31) obj;
        if (e(4) != f31Var.e(4)) {
            return e(4) ? 1 : -1;
        }
        long j = this.f - f31Var.f;
        if (j == 0) {
            j = this.j - f31Var.j;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
