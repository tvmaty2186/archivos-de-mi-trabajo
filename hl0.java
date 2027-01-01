package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hl0 implements m99 {
    public final kl0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public hl0(kl0 kl0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = kl0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // defpackage.m99
    public final long getDurationUs() {
        return this.b;
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        q99 q99Var = new q99(j, jl0.a(this.a.b(j), 0L, this.c, this.d, this.e, this.f));
        return new k99(q99Var, q99Var);
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return true;
    }
}
