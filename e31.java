package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e31 extends s1a implements Comparable {
    public long k;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        e31 e31Var = (e31) obj;
        if (e(4) != e31Var.e(4)) {
            return e(4) ? 1 : -1;
        }
        long j = this.g - e31Var.g;
        if (j == 0) {
            j = this.k - e31Var.k;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
