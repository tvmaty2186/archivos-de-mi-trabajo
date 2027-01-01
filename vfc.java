package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vfc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ tfc b;

    public /* synthetic */ vfc(tfc tfcVar, int i2) {
        this.a = i2;
        this.b = tfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        tfc tfcVar = this.b;
        switch (i2) {
            case 0:
                tfcVar.f = tfcVar.k;
                break;
            default:
                tfcVar.k = null;
                break;
        }
    }
}
