package defpackage;

import io.bidmachine.AdListener;
import io.bidmachine.AdRewardedListener;
import io.bidmachine.BidMachineAd;
import io.bidmachine.g;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ak0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;

    public /* synthetic */ ak0(g gVar, int i2) {
        this.a = i2;
        this.b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                BidMachineAd bidMachineAd = gVar.b;
                AdListener adListener = bidMachineAd.listener;
                if (adListener != null) {
                    bidMachineAd.log("notify AdLoaded");
                    adListener.onAdLoaded(bidMachineAd);
                }
                break;
            case 1:
                BidMachineAd bidMachineAd2 = gVar.b;
                AdListener adListener2 = bidMachineAd2.listener;
                if (adListener2 != null) {
                    bidMachineAd2.log("notify AdImpression");
                    adListener2.onAdImpression(bidMachineAd2);
                }
                break;
            case 2:
                BidMachineAd bidMachineAd3 = gVar.b;
                AdListener adListener3 = bidMachineAd3.listener;
                if (adListener3 != null) {
                    bidMachineAd3.log("notify AdClicked");
                    adListener3.onAdClicked(bidMachineAd3);
                }
                break;
            case 3:
                BidMachineAd bidMachineAd4 = gVar.b;
                AdListener adListener4 = bidMachineAd4.listener;
                if (adListener4 != null && (adListener4 instanceof AdRewardedListener)) {
                    bidMachineAd4.log("notify AdRewarded");
                    ((AdRewardedListener) adListener4).onAdRewarded(bidMachineAd4);
                    break;
                }
                break;
            default:
                BidMachineAd bidMachineAd5 = gVar.b;
                AdListener adListener5 = bidMachineAd5.listener;
                if (adListener5 != null) {
                    bidMachineAd5.log("notify AdExpired");
                    adListener5.onAdExpired(bidMachineAd5);
                }
                break;
        }
    }
}
