package defpackage;

import io.bidmachine.ads.networks.adaptiverendering.measurer.OMMeasurer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class fb7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ OMMeasurer b;

    public /* synthetic */ fb7(OMMeasurer oMMeasurer, int i2) {
        this.a = i2;
        this.b = oMMeasurer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        OMMeasurer oMMeasurer = this.b;
        switch (i2) {
            case 0:
                OMMeasurer.trackImpression$lambda$4(oMMeasurer);
                break;
            case 1:
                OMMeasurer.trackLoaded$lambda$3(oMMeasurer);
                break;
            default:
                OMMeasurer.onClicked$lambda$1(oMMeasurer);
                break;
        }
    }
}
