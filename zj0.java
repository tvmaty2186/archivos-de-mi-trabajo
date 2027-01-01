package defpackage;

import io.bidmachine.AdListener;
import io.bidmachine.BidMachineAd;
import io.bidmachine.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zj0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;
    public final /* synthetic */ eb0 c;

    public /* synthetic */ zj0(g gVar, eb0 eb0Var, int i2) {
        this.a = i2;
        this.b = gVar;
        this.c = eb0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        eb0 eb0Var = this.c;
        g gVar = this.b;
        switch (i2) {
            case 0:
                BidMachineAd bidMachineAd = gVar.b;
                AdListener adListener = bidMachineAd.listener;
                if (adListener != null) {
                    bidMachineAd.log("notify AdShowFailed");
                    adListener.onAdShowFailed(bidMachineAd, eb0Var);
                }
                break;
            default:
                BidMachineAd bidMachineAd2 = gVar.b;
                AdListener adListener2 = bidMachineAd2.listener;
                if (adListener2 != null) {
                    bidMachineAd2.log("notify AdLoadFailed");
                    adListener2.onAdLoadFailed(bidMachineAd2, eb0Var);
                }
                break;
        }
    }
}
