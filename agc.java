package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class agc extends ibc {
    public final /* synthetic */ int e;
    public final /* synthetic */ xfc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ agc(xfc xfcVar, oec oecVar, int i2) {
        super(oecVar);
        this.e = i2;
        this.f = xfcVar;
    }

    @Override // defpackage.ibc
    public final void c() {
        int i2 = this.e;
        xfc xfcVar = this.f;
        switch (i2) {
            case 0:
                xfcVar.I();
                if (xfcVar.V()) {
                    xfcVar.zzj().o.a("Inactivity, disconnecting from the service");
                    xfcVar.U();
                }
                break;
            default:
                xfcVar.zzj().j.a("Tasks have been queued for a long time");
                break;
        }
    }
}
