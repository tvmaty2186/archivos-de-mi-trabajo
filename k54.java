package defpackage;

import io.bidmachine.ads.networks.gam_dynamic.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k54 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ m54 b;
    public final /* synthetic */ e c;

    public /* synthetic */ k54(m54 m54Var, e eVar, int i2) {
        this.a = i2;
        this.b = m54Var;
        this.c = eVar;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        e eVar = this.c;
        m54 m54Var = this.b;
        switch (i2) {
            case 0:
                return String.format("Remove ad from caches (%s, size - %s)", eVar, Integer.valueOf(m54Var.b(eVar.c)));
            default:
                return String.format("Store ad (%s, size - %s)", eVar, Integer.valueOf(m54Var.b(eVar.c)));
        }
    }
}
