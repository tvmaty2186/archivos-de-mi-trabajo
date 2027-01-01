package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z92 implements n99 {
    public final /* synthetic */ aa2 a;

    public z92(aa2 aa2Var) {
        this.a = aa2Var;
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        aa2 aa2Var = this.a;
        return (aa2Var.e * 1000000) / ((long) ((gy9) aa2Var.m).f);
    }

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        aa2 aa2Var = this.a;
        long j2 = (((long) ((gy9) aa2Var.m).f) * j) / 1000000;
        long j3 = aa2Var.b;
        long j4 = aa2Var.c;
        r99 r99Var = new r99(j, iya.i(((((j4 - j3) * j2) / aa2Var.e) + j3) - 30000, j3, j4 - 1));
        return new l99(r99Var, r99Var);
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return true;
    }
}
