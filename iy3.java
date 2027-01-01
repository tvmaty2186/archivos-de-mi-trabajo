package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class iy3 implements m99 {
    public final m99 a;

    public iy3(m99 m99Var) {
        this.a = m99Var;
    }

    @Override // defpackage.m99
    public long getDurationUs() {
        return this.a.getDurationUs();
    }

    @Override // defpackage.m99
    public k99 getSeekPoints(long j) {
        return this.a.getSeekPoints(j);
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return this.a.isSeekable();
    }
}
