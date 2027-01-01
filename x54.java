package defpackage;

import io.bidmachine.ads.networks.gam.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class x54 implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ f b;

    public /* synthetic */ x54(f fVar, int i2) {
        this.a = i2;
        this.b = fVar;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                return String.format("removeFromCaches (%s)", fVar);
            case 1:
                return "onAdShown (" + fVar.d + ")";
            case 2:
                return "onExpired (" + fVar.d + ")";
            case 3:
                return "destroy (" + fVar.d + ")";
            case 4:
                return "load (" + fVar.d + ")";
            default:
                return "onAdLoaded (" + fVar.d + ")";
        }
    }
}
