package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class lfc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xec b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bfc e;

    public /* synthetic */ lfc(bfc bfcVar, xec xecVar, long j, boolean z, int i2) {
        this.a = i2;
        this.b = xecVar;
        this.c = j;
        this.d = z;
        this.e = bfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bfc bfcVar = this.e;
                xec xecVar = this.b;
                bfcVar.Z(xecVar);
                bfc.c0(bfcVar, xecVar, this.c, false, this.d);
                break;
            default:
                bfc bfcVar2 = this.e;
                xec xecVar2 = this.b;
                bfcVar2.Z(xecVar2);
                bfc.c0(bfcVar2, xecVar2, this.c, true, this.d);
                break;
        }
    }
}
