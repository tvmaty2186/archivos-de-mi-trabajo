package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ku9 extends iy3 {
    public final /* synthetic */ m99 b;
    public final /* synthetic */ e61 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku9(e61 e61Var, m99 m99Var, m99 m99Var2) {
        super(m99Var);
        this.c = e61Var;
        this.b = m99Var2;
    }

    @Override // defpackage.iy3, defpackage.m99
    public final k99 getSeekPoints(long j) {
        k99 seekPoints = this.b.getSeekPoints(j);
        q99 q99Var = seekPoints.a;
        long j2 = q99Var.a;
        long j3 = q99Var.b;
        long j4 = this.c.b;
        q99 q99Var2 = new q99(j2, j3 + j4);
        q99 q99Var3 = seekPoints.b;
        return new k99(q99Var2, new q99(q99Var3.a, q99Var3.b + j4));
    }
}
