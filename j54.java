package defpackage;

import io.bidmachine.AdsFormat;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.ads.networks.gam_dynamic.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j54 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ m54 b;
    public final /* synthetic */ NetworkAdUnit c;
    public final /* synthetic */ e d;

    public /* synthetic */ j54(m54 m54Var, NetworkAdUnit networkAdUnit, e eVar, int i2) {
        this.a = i2;
        this.b = m54Var;
        this.c = networkAdUnit;
        this.d = eVar;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        e eVar = this.d;
        NetworkAdUnit networkAdUnit = this.c;
        m54 m54Var = this.b;
        switch (i2) {
            case 0:
                String id = networkAdUnit.getId();
                AdsFormat adsFormat = eVar.c;
                return String.format("Reserve ad (networkAdUnitId - %s, %s, %s / %s)", id, eVar, Integer.valueOf(m54Var.d(adsFormat)), Integer.valueOf(m54Var.b(adsFormat)));
            default:
                String id2 = networkAdUnit.getId();
                AdsFormat adsFormat2 = eVar.c;
                return String.format("UnReserve ad (networkAdUnitId - %s, %s, %s / %s)", id2, eVar, Integer.valueOf(m54Var.d(adsFormat2)), Integer.valueOf(m54Var.b(adsFormat2)));
        }
    }
}
