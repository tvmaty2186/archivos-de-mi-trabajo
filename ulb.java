package defpackage;

import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ulb implements yz6, zz6 {
    public final /* synthetic */ wlb a;

    public ulb(wlb wlbVar) {
        this.a = wlbVar;
    }

    @Override // defpackage.yz6
    public final void o(Object obj) {
        eb0 eb0Var = (eb0) obj;
        this.a.b(eb0Var != null ? eb0Var.b : "Unknown");
    }

    @Override // defpackage.zz6
    public final void onCanceled() {
        this.a.b("Request is canceled");
    }

    @Override // defpackage.yz6
    public final void onSuccess(Object obj) {
        Waterfall.Configuration configuration = (Waterfall.Configuration) obj;
        wlb wlbVar = this.a;
        b7a b7aVar = wlbVar.a;
        if (configuration == null) {
            wlbVar.b("Configuration response is null");
            return;
        }
        az5.b(b7aVar, new tlb(wlbVar, 3));
        wlbVar.c(configuration);
        if (wlbVar.m.get() || !configuration.getShouldBreak()) {
            wlbVar.a();
            return;
        }
        az5.b(b7aVar, new tlb(wlbVar, 1));
        wlbVar.v = null;
        wlbVar.k.set(false);
    }
}
