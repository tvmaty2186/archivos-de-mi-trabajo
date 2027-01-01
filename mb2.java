package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mb2 implements Comparable {
    public final boolean a;
    public final boolean b;

    public mb2(ox3 ox3Var, int i2) {
        this.a = (ox3Var.d & 1) != 0;
        this.b = dc2.d(i2, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        mb2 mb2Var = (mb2) obj;
        return ri1.a.e(this.b, mb2Var.b).e(this.a, mb2Var.a).g();
    }
}
