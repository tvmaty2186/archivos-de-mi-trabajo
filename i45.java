package defpackage;

import io.bidmachine.ads.networks.gam_dynamic.e;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i45 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Waterfall.Result.EstimatedPrice c;

    public /* synthetic */ i45(e eVar, Waterfall.Result.EstimatedPrice estimatedPrice, int i2) {
        this.a = i2;
        this.b = eVar;
        this.c = estimatedPrice;
    }

    @Override // defpackage.kq5
    public final Object get() {
        String strA;
        String strB;
        String str;
        int i2 = this.a;
        Waterfall.Result.EstimatedPrice estimatedPrice = this.c;
        e eVar = this.b;
        switch (i2) {
            case 0:
                strA = e64.a(eVar.d);
                strB = e64.b(estimatedPrice);
                str = "onPaidEvent (";
                break;
            default:
                strA = e64.a(eVar.d);
                strB = e64.b(estimatedPrice);
                str = "onAdLoaded (";
                break;
        }
        return jl5.i(str, strA, ", ", strB, ")");
    }
}
