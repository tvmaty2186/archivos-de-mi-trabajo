package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ogc implements Runnable {
    public final long a;
    public final long b;
    public final /* synthetic */ y8c c;

    public ogc(y8c y8cVar, long j, long j2) {
        this.c = y8cVar;
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gec gecVarZzl = ((ngc) this.c.c).zzl();
        cfa cfaVar = new cfa(17);
        cfaVar.b = this;
        gecVarZzl.R(cfaVar);
    }
}
