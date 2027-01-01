package defpackage;

import io.bidmachine.ads.networks.gam_dynamic.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l54 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public /* synthetic */ l54(e eVar, int i2) {
        this.a = i2;
        this.b = eVar;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                return String.format("Remove cheapest ad (%s)", eVar);
            case 1:
                return yz0.h("load (", e64.a(eVar.d), ")");
            case 2:
                return yz0.h("onExpired (", e64.a(eVar.d), ")");
            case 3:
                return yz0.h("destroy (", e64.a(eVar.d), ")");
            default:
                return yz0.h("onAdShown (", e64.a(eVar.d), ")");
        }
    }
}
