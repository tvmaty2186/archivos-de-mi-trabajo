package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class tlb implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wlb b;

    public /* synthetic */ tlb(wlb wlbVar, int i2) {
        this.a = i2;
        this.b = wlbVar;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        wlb wlbVar = this.b;
        switch (i2) {
            case 0:
                return "(" + wlbVar.d + ") Fail to start loading waterfall";
            case 1:
                return "(" + wlbVar.d + ") Loading completed";
            case 2:
                return "(" + wlbVar.d + ") Request next waterfall";
            default:
                return "(" + wlbVar.d + ") onWaterfallRequestSuccess";
        }
    }
}
