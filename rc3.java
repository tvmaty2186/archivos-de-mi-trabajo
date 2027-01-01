package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rc3 extends sc3 {
    public final qda c;

    public rc3(long j, qda qdaVar) {
        super(j);
        this.c = qdaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // defpackage.sc3
    public final String toString() {
        return super.toString() + this.c;
    }
}
