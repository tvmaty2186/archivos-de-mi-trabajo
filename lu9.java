package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lu9 implements n99 {
    public final /* synthetic */ n99 a;
    public final /* synthetic */ e61 b;

    public lu9(e61 e61Var, n99 n99Var) {
        this.b = e61Var;
        this.a = n99Var;
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        return this.a.getDurationUs();
    }

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        l99 seekPoints = this.a.getSeekPoints(j);
        r99 r99Var = seekPoints.a;
        long j2 = r99Var.a;
        long j3 = r99Var.b;
        long j4 = this.b.b;
        r99 r99Var2 = new r99(j2, j3 + j4);
        r99 r99Var3 = seekPoints.b;
        return new l99(r99Var2, new r99(r99Var3.a, r99Var3.b + j4));
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return this.a.isSeekable();
    }
}
