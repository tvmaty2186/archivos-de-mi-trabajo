package io.bidmachine;

import defpackage.eb0;
import defpackage.w10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e implements AdRequest.AdRequestListener {
    public final /* synthetic */ BidMachineAd a;

    public e(BidMachineAd bidMachineAd) {
        this.a = bidMachineAd;
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestExpired(AdRequest adRequest) {
        BidMachineAd bidMachineAd = this.a;
        if (adRequest == bidMachineAd.adRequest) {
            bidMachineAd.adProcessCallback.processExpired();
        }
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestFailed(AdRequest adRequest, eb0 eb0Var) {
        BidMachineAd bidMachineAd = this.a;
        if (adRequest == bidMachineAd.adRequest) {
            bidMachineAd.processRequestFail(eb0Var);
        }
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestSuccess(AdRequest adRequest, w10 w10Var) {
        BidMachineAd bidMachineAd = this.a;
        if (adRequest == bidMachineAd.adRequest) {
            bidMachineAd.processRequestSuccess(adRequest);
        }
    }
}
