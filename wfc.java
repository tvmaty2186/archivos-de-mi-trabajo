package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wfc implements Runnable {
    public final /* synthetic */ sfc a;
    public final /* synthetic */ sfc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ tfc e;

    public wfc(tfc tfcVar, sfc sfcVar, sfc sfcVar2, long j, boolean z) {
        this.a = sfcVar;
        this.b = sfcVar2;
        this.c = j;
        this.d = z;
        this.e = tfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.S(this.a, this.b, this.c, this.d, null);
    }
}
