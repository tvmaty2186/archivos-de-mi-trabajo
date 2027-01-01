package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class il0 implements n99 {
    public final ll0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public il0(ll0 ll0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = ll0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // defpackage.n99
    public final long getDurationUs() {
        return this.b;
    }

    @Override // defpackage.n99
    public final l99 getSeekPoints(long j) {
        r99 r99Var = new r99(j, jl0.b(this.a.b(j), 0L, this.c, this.d, this.e, this.f));
        return new l99(r99Var, r99Var);
    }

    @Override // defpackage.n99
    public final boolean isSeekable() {
        return true;
    }
}
