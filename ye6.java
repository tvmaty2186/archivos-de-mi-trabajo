package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ye6 extends ne6 {
    public ye6(Object obj, long j, int i2) {
        super(obj, -1, -1, j, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [ne6] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final ye6 b(Object obj) {
        boolean zEquals = this.a.equals(obj);
        ?? ne6Var = this;
        if (!zEquals) {
            ne6Var = new ne6(obj, this.b, this.c, this.d, this.e);
        }
        return new ye6((ne6) ne6Var);
    }

    public ye6(Object obj) {
        super(obj, -1L);
    }
}
