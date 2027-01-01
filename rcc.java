package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rcc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ bdc c;

    public /* synthetic */ rcc(bdc bdcVar, long j, int i2) {
        this.a = i2;
        this.b = j;
        this.c = bdcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        long j = this.b;
        bdc bdcVar = this.c;
        switch (i2) {
            case 0:
                ((n9c) bdcVar).Q(j);
                break;
            default:
                tfc tfcVar = (tfc) bdcVar;
                n9c n9cVar = ((oec) tfcVar.b).q;
                oec.d(n9cVar);
                n9cVar.M(j);
                tfcVar.f = null;
                break;
        }
    }
}
